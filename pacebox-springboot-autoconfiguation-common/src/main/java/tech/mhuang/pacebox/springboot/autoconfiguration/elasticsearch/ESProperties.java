package tech.mhuang.pacebox.springboot.autoconfiguration.elasticsearch;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.elasticsearch.admin.bean.ESInfo;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * elasticsearch属性配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.ELASTICSEARCH)
public class ESProperties extends ESInfo {

    /**
     * auto open elasticsearch enable.
     * default enable false
     */
    private boolean enable;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}