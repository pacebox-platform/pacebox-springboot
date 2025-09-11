package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rocketmq;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.rocketmq.consumer.DefaultRocketmqConsumer;
import tech.mhuang.pacebox.mq.rocketmq.producer.DefaultRocketmqProducer;
import tech.mhuang.pacebox.springboot.core.spring.reflect.SpringReflectInvoke;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * spring 实现rocketmq动态创建对应bean
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SpringRocketmqExternal implements BaseMqExternal {

    /**
     * 创建生产者
     *
     * @param key 产生的key
     * @return rocketmq生产者
     */
    @Override
    public BaseMqProducer createProducer(String key, BaseJsonService jsonService) {
        return SpringContextHolder.registerBean(key, DefaultRocketmqProducer.class, null, jsonService);
    }

    /**
     * 创建消费者
     *
     * @param key 产生的key
     * @return rocketmq消费者
     */
    @Override
    public BaseMqConsumer createConsumer(String key, BaseJsonService jsonService) {
        BaseMqConsumer<BasicDict> rocketmqConsumer = SpringContextHolder.registerBean(key, DefaultRocketmqConsumer.class);
        rocketmqConsumer.invoke(new SpringReflectInvoke());
        return rocketmqConsumer;
    }
}
