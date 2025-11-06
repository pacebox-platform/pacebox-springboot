package tech.mhuang.pacebox.springboot.autoconfiguration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webflux.filter.OrderedWebFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import tech.mhuang.pacebox.core.id.BaseIdeable;
import tech.mhuang.pacebox.core.id.SnowflakeIdeable;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;
import tech.mhuang.pacebox.springboot.core.event.ApplicationClosedEventListener;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;
import tech.mhuang.pacebox.springboot.core.servlet.RequestWebFluxFilter;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * 自动配置注入包.
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@EnableConfigurationProperties(value = SpringBootExtProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.SPRINGBOOT, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
public class SpringBootWebFluxExtAutoConfiguration {

    @Bean
    @ConditionalOnClass(OrderedWebFilter.class)
    public OrderedWebFilter myCustomFilter() {
        return new OrderedWebFilter() {
            @Override
            public int getOrder() {
                return OrderedWebFilter.LOWEST_PRECEDENCE; // 设置过滤器执行的顺序
            }

            @Override
            public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
                return new RequestWebFluxFilter().filter(exchange, chain);
            }
        };
    }

    /**
     * create context process tool
     *
     * @return SpringContextHolder
     */
    @Bean
    @ConditionalOnMissingBean(SpringContextHolder.class)
    public SpringContextHolder springContextHolder() {
        return new SpringContextHolder();
    }

    @Bean
    @ConditionalOnMissingBean(BaseJsonService.class)
    public BaseJsonService jsonConverter() {
        BaseJsonService jsonService = new JacksonJsonService();
        JsonUtil.setJsonConverter(jsonService);
        return jsonService;
    }

    /**
     * create generator id.
     * default used snowflake
     *
     * @return BaseIdeable
     */
    @Bean
    @ConditionalOnMissingBean(BaseIdeable.class)
    public BaseIdeable<String> snowflake() {
        return new SnowflakeIdeable();
    }


    @Bean
    @ConditionalOnProperty(prefix = ConfigConsts.SPRINGBOOT, name = ConfigConsts.STOP_ENABLE, havingValue = ConfigConsts.TRUE, matchIfMissing = true)
    public ApplicationClosedEventListener applicationClosedEventListener() {
        return new ApplicationClosedEventListener();
    }
}