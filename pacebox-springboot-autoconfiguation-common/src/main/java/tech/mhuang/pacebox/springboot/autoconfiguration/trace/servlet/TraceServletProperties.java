package tech.mhuang.pacebox.springboot.autoconfiguration.trace.servlet;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * servlet埋点
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@ConfigurationProperties(prefix = ConfigConsts.TRACE_SERVLET)
public class TraceServletProperties {
    private boolean enable = Boolean.TRUE;
}
