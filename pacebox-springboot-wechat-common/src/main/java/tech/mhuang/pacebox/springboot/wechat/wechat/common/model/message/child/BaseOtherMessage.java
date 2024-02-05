package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.message.child;

import com.fasterxml.jackson.annotation.JsonProperty;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

/**
 * 子消息公共类
 *
 * @author mhuang
 * @since 1.0.0
 */
public class BaseOtherMessage {

    @JsonProperty(WechatConsts.MEDIA_ID)
    private String mediaId;

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public static BaseOtherMessage setMedia(String mediaId) {
        BaseOtherMessage baseOtherMessage = new BaseOtherMessage();
        baseOtherMessage.setMediaId(mediaId);
        return baseOtherMessage;
    }
}
