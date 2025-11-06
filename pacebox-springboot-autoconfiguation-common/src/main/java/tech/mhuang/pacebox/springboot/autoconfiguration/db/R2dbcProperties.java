package tech.mhuang.pacebox.springboot.autoconfiguration.db;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * 配置
 *
 * @author mhuang
 * @since 2025.1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.R2DBC)
public class R2dbcProperties {

    private boolean enabled;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
