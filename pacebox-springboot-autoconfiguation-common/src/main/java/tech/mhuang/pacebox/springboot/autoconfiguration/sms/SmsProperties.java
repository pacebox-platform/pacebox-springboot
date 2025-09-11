package tech.mhuang.pacebox.springboot.autoconfiguration.sms;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.sms.SmsFieldProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.HashMap;
import java.util.Map;

/**
 * 短信配置参数
 *
 * @author mhuang
 * @since 1.0.7
 */
@ConfigurationProperties(prefix = ConfigConsts.SMS)
public class SmsProperties {

    private boolean enable;

    /**
     * 需要配置的bean
     */
    private Map<String, SmsFieldProperties> beanMap = new HashMap<>();

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Map<String, SmsFieldProperties> getBeanMap() {
        return beanMap;
    }

    public void setBeanMap(Map<String, SmsFieldProperties> beanMap) {
        this.beanMap = beanMap;
    }
}
