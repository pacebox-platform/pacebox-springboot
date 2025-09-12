package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.template;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serializable;

/**
 * 微信模板应答
 *
 * @author mhuang
 * @since 1.0.0
 */
public class TemplateReturn implements Serializable {

    @XStreamAlias(WechatConsts.ERROR_CODE)
    @JsonProperty(value = WechatConsts.ERROR_CODE)
    private String errorCode;

    @XStreamAlias(WechatConsts.ERROR_MSG)
    @JsonProperty(value = WechatConsts.ERROR_MSG)
    private String errorMsg;

    @XStreamAlias(WechatConsts.MSG_ID)
    @JsonProperty(value = WechatConsts.MSG_ID)
    private String msgId;

    public TemplateReturn() {
    }

    public TemplateReturn(String errorCode, String errorMsg, String msgId) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.msgId = msgId;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getMsgId() {
        return msgId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }
}