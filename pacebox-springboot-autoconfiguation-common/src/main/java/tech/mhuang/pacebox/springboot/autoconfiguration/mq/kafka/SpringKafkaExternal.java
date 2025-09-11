package tech.mhuang.pacebox.springboot.autoconfiguration.mq.kafka;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.kafka.consumer.DefaultKafkaConsumer;
import tech.mhuang.pacebox.mq.kafka.producer.DefaultKafkaProducer;
import tech.mhuang.pacebox.springboot.core.spring.reflect.SpringReflectInvoke;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * spring 实现kafka动态创建对应bean
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SpringKafkaExternal implements BaseMqExternal {

    /**
     * 创建生产者
     *
     * @param key 产生的key
     * @return kafka生产者
     */
    @Override
    public BaseMqProducer createProducer(String key, BaseJsonService jsonService) {
        return SpringContextHolder.registerBean(key, DefaultKafkaProducer.class);
    }

    /**
     * 创建消费者
     *
     * @param key 产生的key
     * @return kafka消费者
     */
    @Override
    public BaseMqConsumer createConsumer(String key, BaseJsonService jsonService) {
        BaseMqConsumer<BasicDict> kafkaConsumer = SpringContextHolder.registerBean(key, DefaultKafkaConsumer.class);
        kafkaConsumer.invoke(new SpringReflectInvoke());
        return kafkaConsumer;
    }
}
