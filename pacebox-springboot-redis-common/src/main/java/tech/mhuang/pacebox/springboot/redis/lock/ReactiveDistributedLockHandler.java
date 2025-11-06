package tech.mhuang.pacebox.springboot.redis.lock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import reactor.core.publisher.Mono;
import tech.mhuang.pacebox.core.util.StringUtil;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * 响应式分布式锁处理器
 *
 * @author mhuang
 * @since 1.0.0
 */
public class ReactiveDistributedLockHandler {

    private static final Logger log = LoggerFactory.getLogger(ReactiveDistributedLockHandler.class);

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

    private final ReactiveStringRedisTemplate template;

    // Lua脚本用于原子性释放锁（判断值匹配才删除）
    private static final String RELEASE_SCRIPT = "if redis.call('get', KEYS[1]) == ARGV[1] then " + "return redis.call('del', KEYS[1]) " + "else " + "return 0 " + "end";

    public ReactiveDistributedLockHandler(ReactiveStringRedisTemplate reactiveTemplate) {
        this.template = reactiveTemplate;
    }

    /**
     * 尝试获取全局锁（使用默认参数）
     */
    public Mono<Boolean> tryLock(Lock lock) {
        return tryLock(lock, LOCK_TRY_INTERVAL, LOCK_EXPIRE, false);
    }

    /**
     * 尝试获取全局锁
     */
    public Mono<Boolean> tryLock(Lock lock, boolean isOnly) {
        return tryLock(lock, LOCK_TRY_INTERVAL, LOCK_EXPIRE, isOnly);
    }

    /**
     * 尝试获取全局锁
     */
    public Mono<Boolean> tryLock(Lock lock, long tryInterval) {
        return tryLock(lock, tryInterval, LOCK_EXPIRE, false);
    }

    /**
     * 尝试获取全局锁
     */
    public Mono<Boolean> tryLock(Lock lock, long tryInterval, long lockExpireTime) {
        return tryLock(lock, tryInterval, lockExpireTime, false);
    }

    /**
     * 操作Redis获取全局锁（响应式版本）
     */
    public Mono<Boolean> tryLock(Lock lock, long tryInterval, long lockExpireTime, boolean isOnly) {
        if (StringUtil.isEmpty(lock.getName()) || StringUtil.isEmpty(lock.getValue())) {
            return Mono.just(false);
        }

        return attemptToAcquireLock(lock, lockExpireTime, isOnly).repeatWhen(flux -> flux.delayElements(Duration.ofMillis(tryInterval)).takeUntil(i -> !template.hasKey(lock.getName()).block())).take(Duration.ofMillis(LOCK_TRY_TIMEOUT)).filter(Boolean::booleanValue).next().defaultIfEmpty(false);
    }

    /**
     * 单次尝试获取锁
     */
    private Mono<Boolean> attemptToAcquireLock(Lock lock, long lockExpireTime, boolean isOnly) {
        return template.hasKey(lock.getName()).flatMap(exists -> {
            if (!exists) {
                // 键不存在，尝试获取锁
                return template.opsForValue().set(lock.getName(), lock.getValue(), Duration.ofMillis(lockExpireTime)).doOnSuccess(success -> {
                    if (success) {
                        log.debug("成功获取锁: {}", lock.getName());
                    }
                });
            } else if (isOnly) {
                // 存在锁且设置为只能获取一次，直接返回失败
                return Mono.just(false);
            } else {
                // 锁已存在，记录日志并返回失败
                log.debug("锁[{}]已存在！", lock.getName());
                return Mono.just(false);
            }
        });
    }

    /**
     * 释放锁（响应式版本）
     */
    public Mono<Boolean> releaseLock(Lock lock) {
        if (StringUtil.isEmpty(lock.getName())) {
            return Mono.just(false);
        }
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setScriptText(RELEASE_SCRIPT);
        script.setResultType(Long.class); // 根据脚本实际返回类型设置

        // 2. 准备参数
        List<String> keys = Collections.singletonList(lock.getName());
        String[] args = {lock.getValue()};

        // 3. 使用execute方法执行脚本
        return template.execute(script, keys, args)
                .next()
                .map(result -> result > 0)
                .onErrorReturn(false);
    }

    /**
     * 带自动释放的锁使用（推荐使用方式）
     */
    public <T> Mono<T> withLock(Lock lock, Mono<T> businessLogic) {
        return tryLock(lock).flatMap(locked -> {
            if (locked) {
                return businessLogic.doOnSuccess(result -> releaseLock(lock).subscribe()).doOnError(error -> releaseLock(lock).subscribe());
            } else {
                return Mono.error(new RuntimeException("获取分布式锁失败: " + lock.getName()));
            }
        });
    }

    /**
     * 带超时和重试的锁使用
     */
    public <T> Mono<T> withLock(Lock lock, long timeout, TimeUnit unit, Mono<T> businessLogic) {
        Duration timeoutDuration = Duration.ofMillis(unit.toMillis(timeout));

        return tryLock(lock, LOCK_TRY_INTERVAL, LOCK_EXPIRE).timeout(timeoutDuration).flatMap(locked -> {
            if (locked) {
                return businessLogic.doOnTerminate(() -> releaseLock(lock).subscribe());
            } else {
                return Mono.error(new RuntimeException("在超时时间内未能获取锁: " + lock.getName()));
            }
        });
    }

    /**
     * 检查锁是否被当前持有者持有
     */
    public Mono<Boolean> isLockHeldByCurrent(Lock lock) {
        return template.opsForValue().get(lock.getName()).map(currentValue -> Objects.equals(currentValue, lock.getValue())).defaultIfEmpty(false);
    }

    /**
     * 获取锁的剩余过期时间
     */
    public Mono<Duration> getLockTtl(Lock lock) {
        return template.getExpire(lock.getName()).map(ttlSeconds -> ttlSeconds);
    }
}