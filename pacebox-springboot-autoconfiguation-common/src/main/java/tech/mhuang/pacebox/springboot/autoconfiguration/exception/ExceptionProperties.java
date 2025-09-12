package tech.mhuang.pacebox.springboot.autoconfiguration.exception;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * SpringBoot扩展Exception配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.EXCEPTION)
public class ExceptionProperties {

    private boolean enable;

    /**
     * 开启debug则会输出异常到前端
     */
    private boolean debug;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public boolean isDebug() {
        return debug;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }
}