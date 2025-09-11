package tech.mhuang.pacebox.springboot.autoconfiguration.datasecure;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.Map;

/**
 * 加解密配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.DATA_SECURE)
public class DataSecureProperties extends DataSecureInfo {

    Map<String, DataSecureInfo> dataSecurePropertiesMap;

    public Map<String, DataSecureInfo> getDataSecurePropertiesMap() {
        return dataSecurePropertiesMap;
    }

    public void setDataSecurePropertiesMap(Map<String, DataSecureInfo> dataSecurePropertiesMap) {
        this.dataSecurePropertiesMap = dataSecurePropertiesMap;
    }
}
