package tech.mhuang.pacebox.springboot.wechat.wechat.common.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serializable;

/**
 * jsticket应答
 *
 * @author mhuang
 * @since 1.0.0
 */
public class WechatJsTicketReturn implements Serializable {

    @JsonProperty(value = WechatConsts.ERROR_CODE)
    private int errcode;

    @JsonProperty(value = WechatConsts.ERROR_MSG)
    private String errmsg;

    @JsonProperty(value = WechatConsts.ACCESS_TOKEN_FIELD)
    private String ticket;

    @JsonProperty(value = WechatConsts.EXPIRES_IN)
    private String expiresIn;

    public int getErrcode() {
        return errcode;
    }

    public void setErrcode(int errcode) {
        this.errcode = errcode;
    }

    public String getErrmsg() {
        return errmsg;
    }

    public void setErrmsg(String errmsg) {
        this.errmsg = errmsg;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public String getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(String expiresIn) {
        this.expiresIn = expiresIn;
    }
}