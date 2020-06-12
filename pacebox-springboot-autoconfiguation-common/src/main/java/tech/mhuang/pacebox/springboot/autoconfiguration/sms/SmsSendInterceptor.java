package tech.mhuang.pacebox.springboot.autoconfiguration.sms;

import tech.mhuang.pacebox.core.chain.BaseChain;
import tech.mhuang.pacebox.core.chain.BaseInterceptor;
import tech.mhuang.pacebox.springboot.autoconfiguration.sms.domain.SmsSendRequest;
import tech.mhuang.pacebox.springboot.autoconfiguration.sms.domain.SmsSendResult;

/**
 * 短信发送接口拦截
 *
 * @author mhuang
 * @since 1.0.7
 */
public interface SmsSendInterceptor extends BaseInterceptor<BaseChain<SmsSendRequest, SmsSendResult>, SmsSendResult> {

}