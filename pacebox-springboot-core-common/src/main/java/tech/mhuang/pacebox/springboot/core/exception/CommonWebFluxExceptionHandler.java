package tech.mhuang.pacebox.springboot.core.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.webflux.autoconfigure.error.AbstractErrorWebExceptionHandler;
import org.springframework.boot.webflux.error.ErrorAttributes;
import org.springframework.context.ApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.exception.ExceptionUtil;
import tech.mhuang.pacebox.springboot.protocol.Result;

/**
 * webFlux通用异常处理
 *
 * @author mhuang
 * @since 1.0.0
 *
 */
public class CommonWebFluxExceptionHandler extends AbstractErrorWebExceptionHandler implements Ordered {

    private static final Logger log = LoggerFactory.getLogger(CommonWebFluxExceptionHandler.class);
    @Value("${pacebox.springboot.exception.debug:false}")
    private Boolean debug;

    @Value("${system.springboot.error.message:服务器异常,请联系管理员}")
    private String systemErrorMessage;

    @Value("${not.support.error.message:不支持的请求方式}")
    private String notSupportedMessage;

    public CommonWebFluxExceptionHandler(ErrorAttributes errorAttributes,
                                         WebProperties webProperties,
                                         ApplicationContext applicationContext,
                                         ServerCodecConfigurer serverCodecConfigurer) {
        // 调用父类构造函数
        super(errorAttributes, webProperties.getResources(), applicationContext);
        // 设置消息读写器，这对正确生成响应至关重要
        this.setMessageWriters(serverCodecConfigurer.getWriters());
        this.setMessageReaders(serverCodecConfigurer.getReaders());
    }

    @Override
    protected RouterFunction<ServerResponse> getRoutingFunction(ErrorAttributes errorAttributes) {
        // 定义路由：将所有请求的异常处理都路由到renderErrorResponse方法
        return RouterFunctions.route(RequestPredicates.all(), this::renderErrorResponse);
    }

    private Mono<ServerResponse> renderErrorResponse(ServerRequest request) {
        // 1. 从请求属性中获取捕获到的异常
        Throwable error = getError(request);

        // 2. ★ 关键：记录详细的错误日志，包括请求路径和异常信息
        String path = request.path();
        log.error("在请求路径 '{}' 上发生未处理的异常: ", path, error);

        Result result = new Result<>();
        int code = Result.SYS_FAILD;
        String message, field = null;
        switch (error) {
            case BusinessException business -> {
                code = business.getCode();
                message = business.getMessage();
            }
            case WebExchangeBindException bindException -> {
                ObjectError error1 = bindException.getAllErrors().getFirst();
                if (error1 instanceof FieldError violationFieldError) {
                    field = violationFieldError.getField();
                } else {
                    field = error1.getCode();
                }

                message = error1.getDefaultMessage();
            }
            case HttpRequestMethodNotSupportedException ignored ->
                    message = notSupportedMessage + request.method().name();
            default -> message = systemErrorMessage;
        }
        result.setField(field);
        result.setCode(code);
        result.setMessage(message);
        if (debug) {
            result.setExceptionMsg(ExceptionUtil.getMessage(error));
        }
        return ServerResponse.status(code)
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(result));
    }

    @Override
    public int getOrder() {
        return Integer.MIN_VALUE;
    }
}
