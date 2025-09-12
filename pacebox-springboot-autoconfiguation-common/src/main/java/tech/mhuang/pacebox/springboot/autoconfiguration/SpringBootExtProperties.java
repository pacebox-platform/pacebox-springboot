package tech.mhuang.pacebox.springboot.autoconfiguration;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * SpringBoot扩展配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.SPRINGBOOT)
public class SpringBootExtProperties {


    private boolean enable;

    private boolean cross;

    private boolean stopEnable = true;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public boolean isCross() {
        return cross;
    }

    public void setCross(boolean cross) {
        this.cross = cross;
    }

    public boolean isStopEnable() {
        return stopEnable;
    }

    public void setStopEnable(boolean stopEnable) {
        this.stopEnable = stopEnable;
    }
}