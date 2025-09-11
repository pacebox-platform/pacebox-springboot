package tech.mhuang.pacebox.springboot.autoconfiguration.trace.openfeign;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * Feign 配置
 *
 * @author mhuang
 * @since 2021.0.0.4
 */
@ConfigurationProperties(prefix = ConfigConsts.TRACE_OPENFEIGN)
public class TraceOpenFeignProperties {
    private boolean enable = Boolean.TRUE;
    private String skipPattern = "";

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getSkipPattern() {
        return skipPattern;
    }

    public void setSkipPattern(String skipPattern) {
        this.skipPattern = skipPattern;
    }
}