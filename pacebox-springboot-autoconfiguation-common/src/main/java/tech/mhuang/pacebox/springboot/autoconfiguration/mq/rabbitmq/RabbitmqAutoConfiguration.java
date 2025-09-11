package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rabbitmq;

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
import tech.mhuang.pacebox.mq.rabbitmq.global.RabbitmqGlobal;
import tech.mhuang.pacebox.mq.rabbitmq.partition.DefaultRabbitmqPartitionService;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * rabbitmq配置类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnClass({MqFramework.class, RabbitmqGlobal.class})
@EnableConfigurationProperties(value = {RabbitmqProperties.class, RabbitmqThreadPool.class})
@ConditionalOnProperty(prefix = ConfigConsts.RABBITMQ, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@Slf4j
public class RabbitmqAutoConfiguration {

    private final RabbitmqProperties rabbitmqProperties;
    private final RabbitmqThreadPool rabbitmqThreadPool;

    public RabbitmqAutoConfiguration(RabbitmqProperties rabbitmqProperties,
                                     RabbitmqThreadPool rabbitmqThreadPool) {
        this.rabbitmqProperties = rabbitmqProperties;
        this.rabbitmqThreadPool = rabbitmqThreadPool;
    }

    @Bean
    @ConditionalOnMissingBean
    public BaseMqExternal springRabbitmqExternal() {
        return new SpringRabbitmqExternal();
    }

    @Bean
    @ConditionalOnMissingBean
    public MqFramework rabbitmqFramework(BaseMqExternal rabbitmqExternal,
                                         SpringContextHolder springContextHolder,
                                         BaseJsonService jsonService) {
        CheckAssert.check(springContextHolder, "SpringContextHolder不存在");
        CheckAssert.check(this.rabbitmqProperties, "rabbitmqProperties不存在");
        MqFramework framework = new MqFramework(this.rabbitmqProperties);
        rabbitmqThreadPool.initialize();
        framework.executorService(this.rabbitmqThreadPool);
        framework.mqPartitionGeneratorService(new DefaultRabbitmqPartitionService());
        framework.mqExternal(rabbitmqExternal);
        framework.setJsonConverter(jsonService);
        framework.start();
        return framework;
    }
}
