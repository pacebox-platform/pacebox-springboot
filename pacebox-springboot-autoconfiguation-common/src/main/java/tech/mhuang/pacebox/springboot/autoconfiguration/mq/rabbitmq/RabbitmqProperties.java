package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rabbitmq;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.mq.admin.bean.MqInfo;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * rabbitmq配置信息
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.RABBITMQ)
public class RabbitmqProperties extends MqInfo {

    /**
     * open rabbitmq property..
     */
    private boolean enable;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}
