package tech.mhuang.pacebox.springboot.autoconfiguration.trace.openfeign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import io.micrometer.tracing.Tracer;

import java.util.regex.Pattern;

/**
 * feign 拦截器
 *
 * @author mhuang
 * @since 2021.0.0.4
 */
public class TraceOpenFeignRequestInterceptor implements RequestInterceptor {

    private final Tracer tracer;
    private final Pattern compile;

    public TraceOpenFeignRequestInterceptor(Tracer tracer, Pattern compile) {
        this.tracer = tracer;
        this.compile = compile;
    }

    protected boolean isTraced(RequestTemplate request) {
        if (compile != null) {
            return compile.matcher(request.url()).matches();
        }
        return false;
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {
        //TODO 未完成的代码片段,此处埋点封装opentracing请求体
        if (isTraced(requestTemplate)) {
        }
    }
}
