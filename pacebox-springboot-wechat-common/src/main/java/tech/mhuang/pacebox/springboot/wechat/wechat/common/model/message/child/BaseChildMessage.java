package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.message.child;


import java.io.Serial;
import java.io.Serializable;

/**
 * 公共子消息类
 *
 * @author mhuang
 * @since 1.0.0
 */

public class BaseChildMessage extends BaseOtherMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String title;

    private String descption;

    public static BaseChildMessage setChildMessage(String mediaId, String title, String descption) {
        BaseChildMessage baseChildMessage = new BaseChildMessage();
        baseChildMessage.setMediaId(mediaId);
        baseChildMessage.setTitle(title);
        baseChildMessage.setDescption(descption);
        return baseChildMessage;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescption() {
        return descption;
    }

    public void setDescption(String descption) {
        this.descption = descption;
    }
}
