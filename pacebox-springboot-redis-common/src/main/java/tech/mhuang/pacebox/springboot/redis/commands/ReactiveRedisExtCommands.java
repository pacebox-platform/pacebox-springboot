package tech.mhuang.pacebox.springboot.redis.commands;

import org.springframework.data.redis.core.ReactiveHashOperations;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.core.ReactiveValueOperations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tech.mhuang.pacebox.core.util.CollectionUtil;
import tech.mhuang.pacebox.core.util.ObjectUtil;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.springboot.core.json.JsonUtil;

import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReactiveRedisExtCommands implements IReactiveRedisExtCommands {

    private final ReactiveRedisTemplate<String, String> reactiveRedisTemplate;
    private final ReactiveHashOperations<String, String, String> hashOps;
    private final ReactiveValueOperations<String, String> valueOps;

    public ReactiveRedisExtCommands(ReactiveRedisTemplate<String, String> reactiveRedisTemplate) {
        this.reactiveRedisTemplate = reactiveRedisTemplate;
        this.hashOps = reactiveRedisTemplate.opsForHash();
        this.valueOps = reactiveRedisTemplate.opsForValue();
    }

    @Override
    public Mono<Boolean> hset(String key, String field, Object value) {
        String stringValue = convertToString(value);
        return hashOps.put(key, field, stringValue);
    }

    @Override
    public Mono<Boolean> hset(String key, String field, Object value, long seconds) {
        return hset(key, field, value)
                .flatMap(result -> {
                    if (result) {
                        return expire(key, seconds);
                    }
                    return Mono.just(false);
                });
    }

    @Override
    public <T> Mono<Boolean> hmset(String key, Map<String, T> params) {
        if (CollectionUtil.isEmpty(params)) {
            return Mono.just(false);
        }

        Map<String, String> stringMap = params.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> convertToString(entry.getValue())
                ));

        return hashOps.putAll(key, stringMap);
    }

    @Override
    public <T> Mono<T> hget(String key, String field, Class<T> clazz) {
        return hashOps.get(key, field)
                .filter(StringUtil::isNotEmpty)
                .map(value -> JsonUtil.toData(value, clazz));
    }

    @Override
    public <T> Mono<List<T>> hgetList(String key, String field, Class<T> clazz) {
        return hashOps.get(key, field)
                .filter(StringUtil::isNotEmpty)
                .map(value -> JsonUtil.toList(value, clazz))
                .defaultIfEmpty(List.of());
    }

    @Override
    public <T> Mono<Map<String, T>> hgetAll(String key, Class<T> clazz) {
        return hashOps.entries(key)
                .collectMap(
                        Map.Entry::getKey,
                        entry -> JsonUtil.toData(entry.getValue(), clazz)
                )
                .defaultIfEmpty(Map.of());
    }

    @Override
    public <T> Mono<Map<String, List<T>>> hgetAllList(String key, Class<T> clazz) {
        return hashOps.entries(key)
                .collectMap(
                        Map.Entry::getKey,
                        entry -> JsonUtil.toList(entry.getValue(), clazz)
                )
                .defaultIfEmpty(Map.of());
    }

    @Override
    public <T> Mono<List<T>> hvals(String key, Class<T> clazz) {
        return hashOps.values(key)
                .filter(StringUtil::isNotEmpty)
                .map(value -> JsonUtil.toData(value, clazz))
                .collectList()
                .defaultIfEmpty(List.of());
    }

    @Override
    public <T> Mono<List<T>> hmget(String key, Collection<String> fields, Class<T> clazz) {
        if (CollectionUtil.isEmpty(fields)) {
            return Mono.just(List.of());
        }

        return hashOps.multiGet(key, fields)
                .flatMapMany(Flux::fromIterable)
                .filter(StringUtil::isNotEmpty)
                .map(value -> JsonUtil.toData(value, clazz))
                .collectList();
    }

    @Override
    public <T> Mono<T> get(String key, Class<T> clazz) {
        return valueOps.get(key)
                .filter(ObjectUtil::isNotEmpty)
                .map(value -> JsonUtil.toData(value, clazz));
    }

    @Override
    public Mono<Boolean> set(String key, Object value) {
        String stringValue = convertToString(value);
        return valueOps.set(key, stringValue);
    }

    @Override
    public Mono<Boolean> set(String key, Object value, long expireTime) {
        String stringValue = convertToString(value);
        return valueOps.set(key, stringValue, Duration.ofSeconds(expireTime));
    }

    @Override
    public Mono<Long> incr(String key) {
        return valueOps.increment(key);
    }

    @Override
    public Mono<Boolean> expire(String key, long seconds) {
        return reactiveRedisTemplate.expire(key, Duration.ofSeconds(seconds));
    }

    @Override
    public Mono<Long> del(String key) {
        return reactiveRedisTemplate.delete(key);
    }

    @Override
    public Mono<Boolean> exists(String key) {
        return reactiveRedisTemplate.hasKey(key);
    }

    @Override
    public Mono<Boolean> mset(Map<String, Object> map) {
        if (CollectionUtil.isEmpty(map)) {
            return Mono.just(false);
        }

        Map<String, String> stringMap = map.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> convertToString(entry.getValue())
                ));

        return valueOps.multiSet(stringMap);
    }

    @Override
    public <T> Mono<List<T>> mget(Collection<String> keys, Class<T> clazz) {
        if (CollectionUtil.isEmpty(keys)) {
            return Mono.just(List.of());
        }

        return valueOps.multiGet(keys)
                .flatMapMany(Flux::fromIterable)
                .filter(StringUtil::isNotEmpty)
                .map(value -> JsonUtil.toData(value, clazz))
                .collectList();
    }

    /**
     * 对象转字符串
     */
    private String convertToString(Object value) {
        if (value instanceof String) {
            return (String) value;
        }
        return JsonUtil.toString(value);
    }
}
