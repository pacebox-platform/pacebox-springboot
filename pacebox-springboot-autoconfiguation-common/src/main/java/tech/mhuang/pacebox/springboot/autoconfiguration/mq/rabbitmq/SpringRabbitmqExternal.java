package tech.mhuang.pacebox.springboot.autoconfiguration.mq.rabbitmq;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.external.BaseMqConsumer;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.admin.external.BaseMqProducer;
import tech.mhuang.pacebox.mq.rabbitmq.consumer.DefaultRabbitmqConsumer;
import tech.mhuang.pacebox.mq.rabbitmq.producer.DefaultRabbitmqProducer;
import tech.mhuang.pacebox.springboot.core.spring.reflect.SpringReflectInvoke;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * spring 实现Rabbitmq动态创建对应bean
 *
 * @author mhuang
 * @since 1.0.0
 */
public class SpringRabbitmqExternal implements BaseMqExternal {

    /**
     * 创建生产者
     *
     * @param key 产生的key
     * @return Rabbitmq生产者
     */
    @Override
    public BaseMqProducer createProducer(String key, BaseJsonService jsonService) {
        return SpringContextHolder.registerBean(key, DefaultRabbitmqProducer.class, null, jsonService);
    }

    /**
     * 创建消费者
     *
     * @param key 产生的key
     * @return Rabbitmq消费者
     */
    @Override
    public BaseMqConsumer createConsumer(String key, BaseJsonService jsonService) {
        BaseMqConsumer<BasicDict> rabbitmqConsumer = SpringContextHolder.registerBean(key, DefaultRabbitmqConsumer.class);
        rabbitmqConsumer.invoke(new SpringReflectInvoke());
        return rabbitmqConsumer;
    }
}
