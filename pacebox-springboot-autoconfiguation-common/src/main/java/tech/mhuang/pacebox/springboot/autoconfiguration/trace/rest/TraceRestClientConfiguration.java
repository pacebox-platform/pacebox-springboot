package tech.mhuang.pacebox.springboot.autoconfiguration.trace.rest;

import io.micrometer.tracing.Tracer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.regex.Pattern;

/**
 * restTemplate配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnBean(Tracer.class)
@EnableConfigurationProperties(value = TraceRestClientProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.TRACE_RESTCLIENT, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
public class TraceRestClientConfiguration {

    public final Tracer tracer;
    public final TraceRestClientProperties properties;

    public TraceRestClientConfiguration(Tracer tracer, TraceRestClientProperties properties) {
        this.tracer = tracer;
        this.properties = properties;
    }

    @Bean
    public TraceRestTemplateInterceptor traceRestClientInterceptor() {
        return new TraceRestTemplateInterceptor(tracer, Pattern.compile(properties.getSkipPattern()));
    }

    @Configuration
    @ConditionalOnBean(RestClient.class)
    class TraceSingeRestTemplateConfiguration {

        @Bean
        public RestClient tracedRestClient(RestClient restClient) {
            return restClient.mutate()
                    .requestInterceptor(traceRestClientInterceptor())
                    .build();
        }
    }
}