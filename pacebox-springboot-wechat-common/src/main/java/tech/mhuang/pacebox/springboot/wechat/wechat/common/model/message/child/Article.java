package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.message.child;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serial;
import java.io.Serializable;


/**
 * 图文消息
 *
 * @author mhuang
 * @since 1.0.0
 */

@XStreamAlias(WechatConsts.ITEM)
public class Article extends BaseChildMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty(WechatConsts.PICURL)
    private String picUrl;

    private String url;

    public static Article getArticle(String title, String descption, String picUrl, String url) {
        Article article = new Article();
        article.setTitle(title);
        article.setDescption(descption);
        article.setPicUrl(picUrl);
        article.setUrl(url);
        return article;
    }

    public String getPicUrl() {
        return picUrl;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
