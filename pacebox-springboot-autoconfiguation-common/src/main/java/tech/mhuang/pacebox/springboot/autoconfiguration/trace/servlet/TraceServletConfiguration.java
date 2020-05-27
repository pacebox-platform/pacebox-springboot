package tech.mhuang.pacebox.springboot.autoconfiguration.trace.servlet;

import io.opentracing.contrib.web.servlet.filter.ServletFilterSpanDecorator;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.filter.OrderedHiddenHttpMethodFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.HiddenHttpMethodFilter;
import tech.mhuang.pacebox.springboot.core.servlet.WebRequestHeader;
import tech.mhuang.pacebox.springboot.core.servlet.WebResponseHeader;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * servlet配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@EnableConfigurationProperties(value = TraceServletProperties.class)
@ConditionalOnProperty(prefix = TraceServletProperties.PROP, name = "enable", havingValue = "true",matchIfMissing = true)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class TraceServletConfiguration {

    @Bean
    public ServletFilterSpanDecorator servletFilterSpanDecorator() {
        return new TraceServletFilterSpanDecorator();
    }


}
