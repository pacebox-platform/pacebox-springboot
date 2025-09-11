package tech.mhuang.pacebox.springboot.autoconfiguration.oss;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.oss.OssFieldProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.HashMap;
import java.util.Map;

/**
 * OSS配置参数
 *
 * @author mhuang
 * @since 1.0.7
 */
@ConfigurationProperties(prefix = ConfigConsts.OSS)
public class OssProperties {

    private boolean enable;

    /**
     * 需要配置的bean
     */
    private Map<String, OssFieldProperties> beanMap = new HashMap<>();

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Map<String, OssFieldProperties> getBeanMap() {
        return beanMap;
    }

    public void setBeanMap(Map<String, OssFieldProperties> beanMap) {
        this.beanMap = beanMap;
    }
}
