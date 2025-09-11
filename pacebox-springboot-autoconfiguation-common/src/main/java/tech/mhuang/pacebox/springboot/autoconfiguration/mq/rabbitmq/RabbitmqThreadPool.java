package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rabbitmq;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.pool.SpringThreadPool;

/**
 * rabbitmq 线程池
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.RABBITMQ_POOL)
public class RabbitmqThreadPool extends SpringThreadPool {

    public RabbitmqThreadPool() {
        super();
        String DEFAULT_NAME = "RabbitmqThreadPool";
        setBeanName(DEFAULT_NAME);
    }
}