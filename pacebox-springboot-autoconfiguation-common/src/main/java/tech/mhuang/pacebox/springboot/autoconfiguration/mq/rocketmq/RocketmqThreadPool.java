package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rocketmq;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.pool.SpringThreadPool;

/**
 * rocketmq 线程池
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.ROCKETMQ_POOL)
public class RocketmqThreadPool extends SpringThreadPool {

    public RocketmqThreadPool() {
        super();
        String DEFAULT_NAME = "RocketmqThreadPool";
        setBeanName(DEFAULT_NAME);
    }
}