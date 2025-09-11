package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rocketmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.MqFramework;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.rocketmq.global.RocketmqGlobal;
import tech.mhuang.pacebox.mq.rocketmq.partition.DefaultRocketmqPartitionService;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * rocketmq配置类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnClass({MqFramework.class, RocketmqGlobal.class})
@EnableConfigurationProperties(value = {RocketmqProperties.class, RocketmqThreadPool.class})
@ConditionalOnProperty(prefix = ConfigConsts.ROCKETMQ, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@Slf4j
public class RocketmqAutoConfiguration {

    private final RocketmqProperties rocketmqProperties;
    private final RocketmqThreadPool rocketmqThreadPool;

    public RocketmqAutoConfiguration(RocketmqProperties rocketmqProperties,
                                     RocketmqThreadPool rocketmqThreadPool) {
        this.rocketmqProperties = rocketmqProperties;
        this.rocketmqThreadPool = rocketmqThreadPool;
    }

    @Bean
    @ConditionalOnMissingBean
    public BaseMqExternal springRocketmqExternal() {
        return new SpringRocketmqExternal();
    }

    @Bean
    @ConditionalOnMissingBean
    public MqFramework rocketmqFramework(BaseMqExternal rocketmqExternal,
                                         SpringContextHolder springContextHolder,
                                         BaseJsonService jsonService) {
        CheckAssert.check(springContextHolder, "SpringContextHolder不存在");
        CheckAssert.check(this.rocketmqProperties, "rocketmqProperties不存在");
        MqFramework framework = new MqFramework(this.rocketmqProperties);
        rocketmqThreadPool.initialize();
        framework.executorService(this.rocketmqThreadPool);
        framework.mqPartitionGeneratorService(new DefaultRocketmqPartitionService());
        framework.mqExternal(rocketmqExternal);
        framework.setJsonConverter(jsonService);
        framework.start();
        return framework;
    }
}
