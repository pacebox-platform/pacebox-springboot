package tech.mhuang.pacebox.springboot.autoconfiguration.exception;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webflux.error.ErrorAttributes;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.codec.ServerCodecConfigurer;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.exception.CommonWebFluxExceptionHandler;

/**
 * 异常通用处理
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@EnableConfigurationProperties(value = ExceptionProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.EXCEPTION, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
@ConditionalOnClass(org.springframework.web.reactive.DispatcherHandler.class)
public class WebFluxExceptionAutoConfiguration {

    private final ExceptionProperties properties;

    public WebFluxExceptionAutoConfiguration(ExceptionProperties properties) {
        this.properties = properties;
    }

    @Bean
    public CommonWebFluxExceptionHandler commonWebFluxExceptionHandler(ErrorAttributes errorAttributes,
                                                                       WebProperties webProperties,
                                                                       ApplicationContext applicationContext,
                                                                       ServerCodecConfigurer serverCodecConfigurer) {
        return new CommonWebFluxExceptionHandler(errorAttributes, webProperties, applicationContext, serverCodecConfigurer);
    }
}