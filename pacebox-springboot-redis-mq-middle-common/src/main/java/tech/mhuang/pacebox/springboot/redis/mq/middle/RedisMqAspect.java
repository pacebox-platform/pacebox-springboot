package tech.mhuang.pacebox.springboot.redis.mq.middle;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.mq.consumer.bean.MqReceiveBean;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;
import tech.mhuang.pacebox.springboot.core.util.SpringAnnotationUtil;
import tech.mhuang.pacebox.springboot.redis.commands.RedisExtCommands;
import tech.mhuang.pacebox.springboot.redis.lock.DistributedLockHandler;
import tech.mhuang.pacebox.springboot.redis.lock.Lock;
import tech.mhuang.pacebox.springboot.redis.mq.middle.annotation.RedisMq;

/**
 * 拦截Kafka进行处理
 *
 * @author mhuang
 * @since 1.0.0
 */
@Component
@Aspect
@Order(100)
public class RedisMqAspect {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private final RedisExtCommands redisExtCommands;

    private final DistributedLockHandler distributedLockHandler;

    /**
     * redis存放的DB
     */
    @Value("${redisMqDataBase:0}")
    private int redisMqDataBase;

    /**
     * 构造
     *
     * @param redisExtCommands       redisExtCommands
     * @param distributedLockHandler distributedLockHandler
     */
    public RedisMqAspect(RedisExtCommands redisExtCommands, DistributedLockHandler distributedLockHandler) {
        this.redisExtCommands = redisExtCommands;
        this.distributedLockHandler = distributedLockHandler;
    }

    @Pointcut("@annotation(tech.mhuang.pacebox.springboot.redis.mq.middle.annotation.RedisMq)")
    private void mqMsgProcess() {
    }

    /**
     * begin msg
     *
     * @param joinPoint jp
     */
    @Before("mqMsgProcess()")
    public void doBefore(JoinPoint joinPoint) {
        logger.debug("---正在拦截---mq---");
        Object[] obj = joinPoint.getArgs();
        MqReceiveBean mqReceiveBean = (MqReceiveBean) obj[0];
        Lock lock = new Lock();
        String CONSUMER = "-consumer";
        try {
            RedisMq redisMq = SpringAnnotationUtil.getAnnotation(joinPoint, RedisMq.class);
            Boolean notRepeat = redisMq.notRepeat();
            String LOCK = "-lock-";
            lock.setName(mqReceiveBean.getTopic() + LOCK + mqReceiveBean.getOffset() + mqReceiveBean.getMsgId());
            lock.setValue(mqReceiveBean.getMsg().toString());
            if (distributedLockHandler.tryLock(lock, notRepeat)) {
                String value = redisExtCommands.hget(redisMqDataBase, mqReceiveBean.getTopic() + CONSUMER, mqReceiveBean.getOffset() + mqReceiveBean.getMsgId());
                if (StringUtil.isEmpty(value)) {
                    redisExtCommands.hset(redisMqDataBase, mqReceiveBean.getTopic() + CONSUMER, mqReceiveBean.getOffset() + mqReceiveBean.getMsgId(), mqReceiveBean.getMsg());
                } else {
                    logger.error("数据为：{}", JsonUtil.toString(mqReceiveBean));
                    throw new BusinessException("这条消息已经处理过了！");
                }
            }
        } catch (Exception e) {
            if (!(e instanceof BusinessException)) {
                redisExtCommands.hdel(redisMqDataBase, mqReceiveBean.getTopic() + CONSUMER, mqReceiveBean.getOffset() + mqReceiveBean.getMsgId());
            }
        } finally {
            distributedLockHandler.releaseLock(lock);
        }
    }
}
