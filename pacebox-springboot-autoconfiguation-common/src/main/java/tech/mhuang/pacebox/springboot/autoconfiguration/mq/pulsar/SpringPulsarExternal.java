package tech.mhuang.pacebox.springboot.autoconfiguration.mq.pulsar;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.pulsar.consumer.DefaultPulsarConsumer;
import tech.mhuang.pacebox.mq.pulsar.producer.DefaultPulsarProducer;
import tech.mhuang.pacebox.springboot.core.spring.reflect.SpringReflectInvoke;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * spring 实现pulsar动态创建对应bean
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SpringPulsarExternal implements BaseMqExternal {

    /**
     * 创建生产者
     *
     * @param key 产生的key
     * @return pulsar生产者
     */
    @Override
    public BaseMqProducer createProducer(String key, BaseJsonService jsonService) {
        return SpringContextHolder.registerBean(key, DefaultPulsarProducer.class, null, jsonService);
    }

    /**
     * 创建消费者
     *
     * @param key 产生的key
     * @return pulsar消费者
     */
    @Override
    public BaseMqConsumer createConsumer(String key, BaseJsonService jsonService) {
        BaseMqConsumer<BasicDict> pulsarConsumer = SpringContextHolder.registerBean(key, DefaultPulsarConsumer.class);
        pulsarConsumer.invoke(new SpringReflectInvoke());
        return pulsarConsumer;
    }
}
