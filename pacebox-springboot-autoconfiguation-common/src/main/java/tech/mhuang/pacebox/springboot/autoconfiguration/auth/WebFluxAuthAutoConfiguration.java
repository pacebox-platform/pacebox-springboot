package tech.mhuang.pacebox.springboot.autoconfiguration.auth;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.springboot.auth.WebAuthFilter;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * 权限自动注入
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnProperty(prefix = ConfigConsts.AUTH, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@EnableConfigurationProperties(value = {AuthProperties.class})
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
public class WebFluxAuthAutoConfiguration {

    private final AuthProperties properties;

    public WebFluxAuthAutoConfiguration(AuthProperties properties) {
        CheckAssert.check(properties, "not found auth properties");
        this.properties = properties;
    }


    @Bean
    public WebAuthFilter webAuthFilter() {
        WebAuthFilter authFilter = new WebAuthFilter();
        authFilter.setDefaultAuthTypeValue(properties.getFilterDefAuthType());
        authFilter.setUrlPatterns(this.properties.getFilterIncludeUrl());
        return authFilter;
    }
}
