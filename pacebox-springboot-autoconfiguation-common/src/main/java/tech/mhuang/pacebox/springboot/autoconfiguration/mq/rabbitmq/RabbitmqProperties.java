package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rabbitmq;

import lombok.Data;
import lombok.EqualsAndHashCode;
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
@Data
@EqualsAndHashCode(callSuper = false)
public class RabbitmqProperties extends MqInfo {

    /**
     * open rabbitmq property..
     */
    private boolean enable;
}
