package tech.mhuang.pacebox.springboot.autoconfiguration.mq.kafka;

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
import tech.mhuang.pacebox.mq.kafka.global.KafkaGlobal;
import tech.mhuang.pacebox.mq.kafka.partition.DefaultKafkaPartitionService;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * kafka配置类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnClass({MqFramework.class, KafkaGlobal.class})
@EnableConfigurationProperties(value = {KafkaProperties.class, KafkaThreadPool.class})
@ConditionalOnProperty(prefix = ConfigConsts.KAFKA, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@Slf4j
public class KafkaAutoConfiguration {

    private final KafkaProperties kafkaProperties;
    private final KafkaThreadPool kafkaThreadPool;

    public KafkaAutoConfiguration(KafkaProperties kafkaProperties,
                                  KafkaThreadPool kafkaThreadPool) {
        this.kafkaProperties = kafkaProperties;
        this.kafkaThreadPool = kafkaThreadPool;
    }

    @Bean
    @ConditionalOnMissingBean
    public BaseMqExternal springKafkaExternal() {
        return new SpringKafkaExternal();
    }

    @Bean
    @ConditionalOnMissingBean
    public MqFramework kafkaFramework(BaseMqExternal kafkaExternal,
                                      SpringContextHolder springContextHolder,
                                      BaseJsonService jsonService) {
        CheckAssert.check(springContextHolder, "SpringContextHolder不存在");
        CheckAssert.check(this.kafkaProperties, "KafkaProperties不存在");
        MqFramework framework = new MqFramework(this.kafkaProperties);
        kafkaThreadPool.initialize();
        framework.executorService(this.kafkaThreadPool);
        framework.mqPartitionGeneratorService(new DefaultKafkaPartitionService());
        framework.mqExternal(kafkaExternal);
        framework.setJsonConverter(jsonService);
        framework.start();
        return framework;
    }
}
