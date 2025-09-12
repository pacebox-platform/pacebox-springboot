package tech.mhuang.pacebox.springboot.autoconfiguration.trace.mybatis;


import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * mybatis埋点
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.TRACE_MYBATIS)
public class TraceMybatisProperties {
    private boolean enable = Boolean.TRUE;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}