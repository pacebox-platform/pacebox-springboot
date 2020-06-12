package tech.mhuang.pacebox.springboot.autoconfiguration.trace.sms;

import com.alibaba.fastjson.JSON;
import io.opentracing.Span;
import io.opentracing.Tracer;
import io.opentracing.tag.Tags;
import lombok.extern.slf4j.Slf4j;
import tech.mhuang.pacebox.core.chain.BaseChain;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.util.ObjectUtil;
import tech.mhuang.pacebox.springboot.autoconfiguration.sms.SmsSendInterceptor;
import tech.mhuang.pacebox.springboot.autoconfiguration.sms.domain.SmsSendRequest;
import tech.mhuang.pacebox.springboot.autoconfiguration.sms.domain.SmsSendResult;

/**
 * 短信埋点
 *
 * @author mhuang
 * @since 1.0.0
 */
@Slf4j
public class TraceSmsTemplateInteceptor implements SmsSendInterceptor {

    private final Tracer tracer;


    public TraceSmsTemplateInteceptor(Tracer tracer) {
        this.tracer = tracer;
    }

    @Override
    public SmsSendResult interceptor(BaseChain<SmsSendRequest, SmsSendResult> chain) {
        SmsSendResult result;
        SmsSendRequest request = chain.request();
        Span span = tracer.buildSpan(request.getType())
                .withTag(Tags.SPAN_KIND.getKey(), Tags.SPAN_KIND_CLIENT)
                .start();
        Tags.COMPONENT.set(span, "sms");
        span.setTag("request.body", JSON.toJSONString(request));
        try{
            result = chain.procced(request);
            if (ObjectUtil.isEmpty(result.getThrowable())) {
                span.setTag("response.body", JSON.toJSONString(result));
            }else{
                Tags.ERROR.set(span, true);
                Throwable e = result.getThrowable();
                StackTraceElement[] stes = e.getStackTrace();
                StringBuilder errDetailMsg = new StringBuilder();
                if (stes != null && stes.length > 0) {
                    for (StackTraceElement ste : stes) {
                        errDetailMsg.append(ste.toString());
                        errDetailMsg.append(System.getProperty("line.separator"));
                    }
                }
                BasicDict basicDict = new BasicDict();
                basicDict.set("event", Tags.ERROR.getKey()).set("error.object", e).set("error.detail", errDetailMsg);
                span.log(basicDict);
            }
        }
        finally {
            span.finish();
        }
        return result;
    }
}
