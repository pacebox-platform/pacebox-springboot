package tech.mhuang.pacebox.springboot.auth;

import io.jsonwebtoken.ExpiredJwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.util.ObjectUtil;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.jwt.admin.JwtFramework;
import tech.mhuang.pacebox.jwt.admin.bean.Jwt;
import tech.mhuang.pacebox.springboot.core.constans.Global;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;
import tech.mhuang.pacebox.springboot.core.spring.util.DataUtil;
import tech.mhuang.pacebox.springboot.core.spring.util.IpUtil;
import tech.mhuang.pacebox.springboot.protocol.GlobalHeader;
import tech.mhuang.pacebox.springboot.protocol.Result;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * 通用权限处理
 *
 * @author mhuang
 * @since 1.0.0
 */
public class WebAuthFilter implements WebFilter, Ordered {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private String defaultAuthTypeValue;
    private List<String> urlPatterns;
    private final PathMatcher pathMatcher = new AntPathMatcher();
    public String getDefaultAuthTypeValue() {
        return defaultAuthTypeValue;
    }

    public void setDefaultAuthTypeValue(String defaultAuthTypeValue) {
        this.defaultAuthTypeValue = defaultAuthTypeValue;
    }

    public void setUrlPatterns(List<String> urlPatterns) {
        this.urlPatterns = urlPatterns;
    }

    private Mono<Void> setResponseCors(ServerWebExchange exchange, BusinessException e) {
        ServerHttpResponse response = exchange.getResponse();
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        Result<?> result = DataUtil.copyTo(e, Result.class);
        DataBuffer dataBuffer = response.bufferFactory().wrap(JsonUtil.toString(result).getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(dataBuffer));
    }

    private boolean shouldFilter(ServerHttpRequest request) {
        String requestPath = request.getURI().getPath();
        // 实现您的URL匹配逻辑，例如：
        return urlPatterns.parallelStream().anyMatch(pattern  -> pathMatcher.match(pattern, requestPath));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        try {
            ServerHttpRequest request = exchange.getRequest();
            logger.debug("请求的URL:{},请求类型:{}", request.getURI(), request.getMethod());
            if (!shouldFilter(request)) {
                // 如果不需要认证，直接放行
                return chain.filter(exchange);
            }
            GlobalHeader globalHeader = new GlobalHeader<>();
            globalHeader.setIp(IpUtil.getIp(request));
            globalHeader.setSource(request.getHeaders().getFirst(Global.SOURCE));
            globalHeader.setVersion(request.getHeaders().getFirst(Global.VERSION));
            globalHeader.setTenantId(request.getHeaders().getFirst(Global.TENANT_ID));
            globalHeader.setLang(request.getHeaders().getFirst(Global.LANGUAGE));
            HttpHeaders headerNames = request.getHeaders();
            for (String headerName : headerNames.toSingleValueMap().keySet()) {
                if (!Global.IGNORE_HEADER.contains(headerName)) {
                    globalHeader.getExtraMap().put(headerName, request.getHeaders().getFirst(headerName).replaceAll("\"", "'"));
                }
            }
            JwtFramework jwtFramework = SpringContextHolder.getBean(JwtFramework.class);
            String authType = request.getHeaders().getFirst(Global.AUTH_TYPE);
            String auth = null, headerName = null;
            if (StringUtil.isEmpty(authType)) {
                authType = defaultAuthTypeValue;
                if (StringUtil.isEmpty(authType)) {
                    return chain.filter(exchange);
                }
            }
            Jwt.JwtBean jwtBean = jwtFramework.getJwt().getBeanMap().get(authType);
            if (ObjectUtil.isNotEmpty(jwtBean)) {
                auth = request.getHeaders().getFirst(jwtBean.getType());
                headerName = jwtBean.getHeaderName();
            }
            if(StringUtil.isEmpty(auth)){
                ServerHttpRequest newRequest = request.mutate()
                        .header(Global.GLOBAL_HEADER, JsonUtil.toString(globalHeader)) // 设置你的全局头信息
                        .build();

                // 3. 使用新的请求对象创建一个新的 ServerWebExchange
                ServerWebExchange newExchange = exchange.mutate().request(newRequest).build();

                return chain.filter(newExchange)
                        .contextWrite(Context.of(Global.GLOBAL_HEADER, globalHeader));
            }
            else if (StringUtil.length(auth) > headerName.length()) {
                logger.debug("当前调用的token:{}", auth);
                String token = StringUtil.substringAfter(auth, headerName);
                try {
                    Map<String, Object> claimMap = jwtFramework.getProducer(authType).parse(token);
                    if (claimMap != null) {
                        globalHeader.setToken(token.trim());
                        globalHeader.setType((String) claimMap.get(Global.TYPE));
                        globalHeader.setCompanyId(claimMap.get(Global.COMPANY_ID));
                        globalHeader.setUserId(claimMap.get(Global.USER_ID));
                    } else {
                        throw new BusinessException(Result.TOKEN_EXPIRED, Result.TOKEN_IS_VALID_MSG);
                    }
                } catch (ExpiredJwtException e) {
                    logger.error("token已过期", e);
                    throw new BusinessException(Result.TOKEN_EXPIRED, Result.TOKEN_EXPIRED_MSG);
                } catch (Exception e) {
                    logger.error("token异常", e);
                    throw new BusinessException(Result.TOKEN_EXPIRED, Result.TOKEN_IS_VALID_MSG);
                }
            } else {
                logger.error("token:{}无效，长度不一致", auth);
                throw new BusinessException(Result.TOKEN_EXPIRED, Result.TOKEN_IS_VALID_MSG);
            }
            ServerHttpRequest newRequest = request.mutate()
                    .header(Global.GLOBAL_HEADER, JsonUtil.toString(globalHeader)) // 设置你的全局头信息
                    .build();

            // 3. 使用新的请求对象创建一个新的 ServerWebExchange
            ServerWebExchange newExchange = exchange.mutate().request(newRequest).build();

            return chain.filter(newExchange)
                    .contextWrite(Context.of(Global.GLOBAL_HEADER, globalHeader));
        } catch (BusinessException e) {
            return setResponseCors(exchange, e);
        }
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }
}
