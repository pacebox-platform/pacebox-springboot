package tech.mhuang.pacebox.springboot.autoconfiguration;

/**
 * 配置常量
 *
 * @author mhuang
 * @since 1.0.0
 */
public class ConfigConsts {
    public static final String PROP = "pacebox.";
    public static final String SPRINGBOOT = PROP + "springboot";
    public static final String AUTH = SPRINGBOOT + ".auth";
    public static final String REST = SPRINGBOOT + ".rest";
    public static final String RESTCLIENT = SPRINGBOOT + ".rest-client";
    public static final String REST_SINGLE = SPRINGBOOT + ".single";
    public static final String REST_MICRO = SPRINGBOOT + ".micro";
    public static final String DATA_SECURE = SPRINGBOOT + ".data-secure";
    public static final String R2DBC = SPRINGBOOT + ".r2dbc";
    public static final String ELASTICSEARCH = SPRINGBOOT + ".elasticsearch";
    public static final String JWT = SPRINGBOOT + ".jwt";
    public static final String KAFKA = SPRINGBOOT + ".kafka";
    public static final String PULSAR = SPRINGBOOT + ".pulsar";
    public static final String RABBITMQ = SPRINGBOOT + ".rabbitmq";
    public static final String ROCKETMQ = SPRINGBOOT + ".rocketmq";
    public static final String KAFKA_POOL = KAFKA + ".pool";
    public static final String PULSAR_POOL = PULSAR + ".pool";
    public static final String RABBITMQ_POOL = RABBITMQ + ".pool";
    public static final String ROCKETMQ_POOL = ROCKETMQ + ".pool";
    public static final String REDIS = SPRINGBOOT + ".redis";
    public static final String SWAGGER = SPRINGBOOT + ".swagger";
    public static final String TASK = SPRINGBOOT + ".task";
    public static final String WECHAT = SPRINGBOOT + ".wechat";
    public static final String WECHAT_POOL = WECHAT + ".pool";
    public static final String SMS = SPRINGBOOT + ".sms";
    public static final String OSS = SPRINGBOOT + ".oss";

    public static final String ENABLE = "enable";
    public static final String TRACE = SPRINGBOOT + ".trace";
    public static final String TRACE_SMS = TRACE + ".sms";
    public static final String TRACE_REDIS = TRACE + ".redis";
    public static final String TRACE_MYBATIS = TRACE + ".mybatis";
    public static final String TRACE_REST = TRACE + ".rest";
    public static final String TRACE_RESTCLIENT = TRACE + ".rest-client";
    public static final String TRACE_OKHTTP = TRACE + ".okhttp";
    public static final String TRACE_OPENFEIGN = TRACE + ".openfeign";

    public static final String EXCEPTION = SPRINGBOOT + ".exception";
    public static final String VALIDATION = SPRINGBOOT + ".validation";

    public static final String TRUE = "true";
    public static final String CORS = SPRINGBOOT + ".cors";
    public static final String PERMISSION = SPRINGBOOT + ".permission";
    public static final String STOP_ENABLE = "stopEnable";
}
