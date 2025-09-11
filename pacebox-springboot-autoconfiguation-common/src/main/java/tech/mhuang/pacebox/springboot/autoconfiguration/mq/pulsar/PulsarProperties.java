package tech.mhuang.pacebox.springboot.autoconfiguration.mq.pulsar;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.mq.admin.bean.MqInfo;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * pulsar配置信息
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.PULSAR)
@Data
@EqualsAndHashCode(callSuper = false)
public class PulsarProperties extends MqInfo {

    /**
     * open pulsar property..
     */
    private boolean enable;
}
