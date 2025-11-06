package tech.mhuang.pacebox.springboot.redis.commands;

import org.springframework.data.redis.core.ReactiveRedisTemplate;
import reactor.core.publisher.Mono;

@FunctionalInterface
public interface ReactiveRedisCommand<T> {

    /**
     * 执行 Redis 命令
     * @param reactiveRedisTemplate 响应式 Redis 模板
     * @return 命令执行结果
     */
    Mono<T> executeCommand(ReactiveRedisTemplate<String, Object> reactiveRedisTemplate);
}
