package tech.mhuang.pacebox.springboot.autoconfiguration.mq.pulsar;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.pool.SpringThreadPool;

/**
 * pulsar 线程池
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.PULSAR_POOL)
public class PulsarThreadPool extends SpringThreadPool {

    public PulsarThreadPool() {
        super();
        String DEFAULT_NAME = "PulsarThreadPool";
        setBeanName(DEFAULT_NAME);
    }
}