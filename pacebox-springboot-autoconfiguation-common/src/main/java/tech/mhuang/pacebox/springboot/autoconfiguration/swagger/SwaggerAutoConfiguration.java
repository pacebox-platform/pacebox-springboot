package tech.mhuang.pacebox.springboot.autoconfiguration.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * swagger自动注册
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnProperty(prefix = ConfigConsts.SWAGGER, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@EnableConfigurationProperties(SwaggerProperties.class)
public class SwaggerAutoConfiguration {

    private final SwaggerProperties properties;

    public SwaggerAutoConfiguration(SwaggerProperties properties) {
        this.properties = properties;
    }

    @Bean
    public TagJavaDocOpenApiCustomizer  swaggerCustomizer() {
        return new TagJavaDocOpenApiCustomizer();
    }

    @Bean
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
    public SwaggerWebFluxConfig swaggerWebFluxConfig() {
        return new SwaggerWebFluxConfig();
    }

    /**
     * create api info
     *
     * @return openApi
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(this.properties.getTitle())
                        .description(this.properties.getDescription())
                        .version(this.properties.getVersion())
                        .license(new License().url(this.properties.getLicenseUrl()).name(this.properties.getLicenseName()))
                        .termsOfService(this.properties.getTermsOfServiceUrl())
                )
                .components(new Components()
                        .addSchemas("Result", new Schema<>()
                                .description("统一应答结果")
                                .addProperty("code", new IntegerSchema().description("应答id"))
                                .addProperty("field", new StringSchema().description("错误字段名"))
                                .addProperty("message", new StringSchema().description("返回消息内容"))
                                .addProperty("exceptionMsg", new StringSchema().description("异常信息"))
                                .addProperty("data", new ObjectSchema().description("数据")))
                );
    }

}