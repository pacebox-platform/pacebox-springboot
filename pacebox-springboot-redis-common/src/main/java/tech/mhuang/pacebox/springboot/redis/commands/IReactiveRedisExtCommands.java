package tech.mhuang.pacebox.springboot.redis.commands;

import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface IReactiveRedisExtCommands {

    // Hash 操作
    Mono<Boolean> hset(String key, String field, Object value);
    Mono<Boolean> hset(String key, String field, Object value, long seconds);

    <T> Mono<Boolean> hmset(String key, Map<String, T> params);

    <T> Mono<T> hget(String key, String field, Class<T> clazz);
    <T> Mono<List<T>> hgetList(String key, String field, Class<T> clazz);

    <T> Mono<Map<String, T>> hgetAll(String key, Class<T> clazz);
    <T> Mono<Map<String, List<T>>> hgetAllList(String key, Class<T> clazz);

    <T> Mono<List<T>> hvals(String key, Class<T> clazz);
    <T> Mono<List<T>> hmget(String key, Collection<String> fields, Class<T> clazz);

    // String 操作
    <T> Mono<T> get(String key, Class<T> clazz);
    Mono<Boolean> set(String key, Object value);
    Mono<Boolean> set(String key, Object value, long expireTime);
    Mono<Long> incr(String key);

    // Key 操作
    Mono<Boolean> expire(String key, long seconds);
    Mono<Long> del(String key);
    Mono<Boolean> exists(String key);

    // 批量操作
    Mono<Boolean> mset(Map<String, Object> map);
    <T> Mono<List<T>> mget(Collection<String> keys, Class<T> clazz);
}
