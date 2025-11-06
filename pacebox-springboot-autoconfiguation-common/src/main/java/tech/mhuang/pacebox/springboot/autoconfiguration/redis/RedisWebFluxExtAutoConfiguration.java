package tech.mhuang.pacebox.springboot.autoconfiguration.redis;

import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.data.redis.autoconfigure.DataRedisAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import tech.mhuang.pacebox.core.date.DatePattern;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.redis.commands.IReactiveRedisExtCommands;
import tech.mhuang.pacebox.springboot.redis.commands.ReactiveRedisExtCommands;
import tech.mhuang.pacebox.springboot.redis.lock.ReactiveDistributedLockHandler;
import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.text.SimpleDateFormat;

/**
 * redis自动注册
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@AutoConfigureAfter(DataRedisAutoConfiguration.class)
@EnableConfigurationProperties(value = RedisExtProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.REDIS, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
public class RedisWebFluxExtAutoConfiguration {


    @Bean
    @ConditionalOnClass(ReactiveRedisConnectionFactory.class)
    public ReactiveRedisTemplate<String, Object> reactiveRedisTemplate(
            ReactiveRedisConnectionFactory reactiveRedisConnectionFactory) {

        ObjectMapper objectMapper = JsonMapper.builder()
                .enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES)
                .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                .enable(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS)
                .defaultDateFormat(new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN))
                .build();
        StringRedisSerializer keySerializer = new StringRedisSerializer();
        GenericJacksonJsonRedisSerializer valueSerializer = new GenericJacksonJsonRedisSerializer(objectMapper);

        RedisSerializationContext.RedisSerializationContextBuilder<String, Object> builder =
                RedisSerializationContext.newSerializationContext(keySerializer);

        RedisSerializationContext<String, Object> context = builder
                .value(valueSerializer)
                .hashKey(keySerializer)
                .hashValue(valueSerializer)
                .build();

        return new ReactiveRedisTemplate<>(reactiveRedisConnectionFactory, context);
    }

    /**
     * 响应式 Redis 扩展命令
     */
    @Bean
    @ConditionalOnBean(ReactiveRedisTemplate.class)
    public <V> IReactiveRedisExtCommands reactiveRedisExtCommands(
            ReactiveRedisTemplate<String, String> reactiveRedisTemplate) {
        return new ReactiveRedisExtCommands(reactiveRedisTemplate);
    }

    /**
     * 响应式分布式锁处理器
     */
    @Bean
    @ConditionalOnBean(ReactiveStringRedisTemplate.class)
    public ReactiveDistributedLockHandler reactiveDistributedLockHandler(
            ReactiveStringRedisTemplate reactiveStringRedisTemplate) {
        return new ReactiveDistributedLockHandler(reactiveStringRedisTemplate);
    }
}