package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rocketmq;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.mq.admin.bean.MqInfo;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * rocketmq配置信息
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.ROCKETMQ)
@Data
@EqualsAndHashCode(callSuper = false)
public class RocketmqProperties extends MqInfo {

    /**
     * open rocketmq property..
     */
    private boolean enable;
}
