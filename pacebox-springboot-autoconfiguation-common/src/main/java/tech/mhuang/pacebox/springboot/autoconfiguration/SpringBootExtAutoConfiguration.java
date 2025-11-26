package tech.mhuang.pacebox.springboot.autoconfiguration;

import io.undertow.Undertow;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.undertow.servlet.UndertowServletWebServerFactory;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Role;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;
import tech.mhuang.pacebox.core.id.BaseIdeable;
import tech.mhuang.pacebox.core.id.SnowflakeIdeable;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.json.jackson.JacksonJsonService;
import tech.mhuang.pacebox.springboot.autoconfiguration.web.UndertowServerFactoryCustomizer;
import tech.mhuang.pacebox.springboot.core.event.ApplicationClosedEventListener;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;
import tech.mhuang.pacebox.springboot.core.servlet.RequestFilter;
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
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Role(BeanDefinition.ROLE_INFRASTRUCTURE)
public class SpringBootExtAutoConfiguration {

    @Bean
    @ConditionalOnClass(OncePerRequestFilter.class)
    @Order(Integer.MIN_VALUE + 1)
    public FilterRegistrationBean<RequestFilter> requestRegisterBean() {
        RequestFilter requestFilter = new RequestFilter();
        FilterRegistrationBean<RequestFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(requestFilter);
        registration.setOrder(Integer.MIN_VALUE);
        registration.addUrlPatterns("/*");
        registration.setName("RequestFilter");
        return registration;
    }


    /**
     * create context process tool
     *
     * @return SpringContextHolder
     */
    @Bean
    @Lazy
    @ConditionalOnMissingBean(SpringContextHolder.class)
    @Role(BeanDefinition.ROLE_INFRASTRUCTURE)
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

    /**
     * undertow警告去除
     *
     * @since 2021.0.5.0
     */
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    @ConditionalOnBean(UndertowServletWebServerFactory.class)
    public static final class WebMvcConfig {
        @Bean
        @ConditionalOnClass(Undertow.class)
        public UndertowServerFactoryCustomizer getUndertowServerFactoryCustomizer() {
            return new UndertowServerFactoryCustomizer();
        }
    }
}