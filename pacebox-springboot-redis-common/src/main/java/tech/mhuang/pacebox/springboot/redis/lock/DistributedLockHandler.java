package tech.mhuang.pacebox.springboot.redis.lock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.ReturnType;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.serializer.RedisSerializer;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.core.util.ThreadUtil;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * 分布式锁
 *
 * @author mhuang
 * @since 1.0.0
 */
public class DistributedLockHandler {

    private static final Logger log = LoggerFactory.getLogger(DistributedLockHandler.class);

    /**
     * 单个业务持有锁的时间30s，防止死锁
     */
    private final static long LOCK_EXPIRE = 30 * 1000L;
    /**
     * 默认30ms尝试一次
     */
    private final static long LOCK_TRY_INTERVAL = 30L;
    /**
     * 默认尝试20s
     */
    private final static long LOCK_TRY_TIMEOUT = 20 * 1000L;

    private StringRedisTemplate template;

    public void setTemplate(StringRedisTemplate template) {
        this.template = template;
    }

    public DistributedLockHandler() {

    }

    public DistributedLockHandler(StringRedisTemplate template) {
        this.template = template;
    }

    /**
     * 尝试获取全局锁
     *
     * @param lock 锁的名称
     * @return true 获取成功，false获取失败
     */
    public boolean tryLock(Lock lock) {
        return getLock(lock, LOCK_TRY_INTERVAL, LOCK_EXPIRE, false);
    }

    /**
     * 尝试获取全局锁
     *
     * @param lock   锁的名称
     * @param isOnly 是否只能获取一次锁
     * @return true 获取成功，false获取失败
     */
    public boolean tryLock(Lock lock, boolean isOnly) {
        return getLock(lock, LOCK_TRY_INTERVAL, LOCK_EXPIRE, isOnly);
    }


    /**
     * 尝试获取全局锁
     *
     * @param lock        锁的名称
     * @param tryInterval 多少毫秒尝试获取一次
     * @return true 获取成功，false获取失败
     */
    public boolean tryLock(Lock lock, long tryInterval) {
        return getLock(lock, tryInterval, LOCK_EXPIRE, false);
    }

    /**
     * 尝试获取全局锁
     *
     * @param lock           锁的名称
     * @param tryInterval    多少毫秒尝试获取一次
     * @param lockExpireTime 锁的过期
     * @return true 获取成功，false获取失败
     */
    public boolean tryLock(Lock lock, long tryInterval, long lockExpireTime) {
        return getLock(lock, tryInterval, lockExpireTime, false);
    }


    /**
     * 操作redis获取全局锁
     *
     * @param lock           锁的名称
     * @param tryInterval    多少ms尝试一次
     * @param lockExpireTime 获取成功后锁的过期时间
     * @param isOnly         是否只能获取一次锁
     * @return true 获取成功，false获取失败
     */
    public boolean getLock(Lock lock, long tryInterval, long lockExpireTime, boolean isOnly) {
        if (StringUtil.isEmpty(lock.getName()) || StringUtil.isEmpty(lock.getValue())) {
            return false;
        }
        do {
            if (!template.hasKey(lock.getName())) {
                ValueOperations<String, String> ops = template.opsForValue();
                ops.set(lock.getName(), lock.getValue(), lockExpireTime, TimeUnit.MILLISECONDS);
                return true;
            } else if (isOnly) {
                return false;
            } else {//存在锁
                log.debug("lock[{}] exist!！！", lock.getName());
            }
            ThreadUtil.sleep(tryInterval);
        } while (template.hasKey(lock.getName()));
        return false;
    }

    final String script = "if redis.call('get', KEYS[1]) == ARGV[1] then return redis.call('del', KEYS[1]) else return 0 end";

    /**
     * 释放锁
     *
     * @param lock 释放的锁
     */
    public void releaseLock(Lock lock) {
        if (StringUtil.isNotEmpty(lock.getName())) {
            template.execute((RedisConnection connection) -> {
                RedisSerializer<String> serializer = template.getStringSerializer();
                return connection.scriptingCommands().eval(Objects.requireNonNull(serializer.serialize(script)), ReturnType.BOOLEAN, 1, serializer.serialize(lock.getName()), serializer.serialize(lock.getValue()));
            });
        }
    }
}