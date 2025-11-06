package tech.mhuang.pacebox.springboot.autoconfiguration.db;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.r2dbc.mapping.R2dbcMappingContext;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

@Configuration
@ConditionalOnClass(ConnectionFactory.class)
@EnableConfigurationProperties(value = R2dbcProperties.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
@ConditionalOnProperty(prefix = ConfigConsts.R2DBC, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
public class R2dbcAutoConfiguration {

    @Bean
    public R2dbcMappingContext r2dbcMappingContext() {
        R2dbcMappingContext context = new R2dbcMappingContext();
        // 设置命名策略，将驼峰属性名转换为下划线列名
        context.setForceQuote(true);
        return context;
    }
    @Primary
    @Bean("r2dbcTransactionManager")
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }
}
