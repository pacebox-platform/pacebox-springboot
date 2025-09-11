package tech.mhuang.pacebox.springboot.autoconfiguration.validate;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.core.charset.CharsetType;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * 验证配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.VALIDATION)
public class ValidationProperties {

    private boolean enable;

    private boolean alwaysUseMessageFormat = Boolean.FALSE;

    private boolean useCodeAsDefaultMessage = Boolean.FALSE;

    /**
     * 默认提供i18n和custom扩展
     */
    private String[] baseNames = {"i18n/message", "custom/message"};

    private String encoding = CharsetType.UTF_8_NAME;

    private int seconds = 3600;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public boolean isAlwaysUseMessageFormat() {
        return alwaysUseMessageFormat;
    }

    public void setAlwaysUseMessageFormat(boolean alwaysUseMessageFormat) {
        this.alwaysUseMessageFormat = alwaysUseMessageFormat;
    }

    public boolean isUseCodeAsDefaultMessage() {
        return useCodeAsDefaultMessage;
    }

    public void setUseCodeAsDefaultMessage(boolean useCodeAsDefaultMessage) {
        this.useCodeAsDefaultMessage = useCodeAsDefaultMessage;
    }

    public String[] getBaseNames() {
        return baseNames;
    }

    public void setBaseNames(String[] baseNames) {
        this.baseNames = baseNames;
    }

    public String getEncoding() {
        return encoding;
    }

    public void setEncoding(String encoding) {
        this.encoding = encoding;
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }
}