package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.menu;

import com.fasterxml.jackson.annotation.JsonProperty;
import tech.mhuang.pacebox.core.util.CollectionUtil;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;


/**
 * 微信菜单
 *
 * @author mhuang
 * @since 1.0.0
 */
public class Button implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String name;

    private String type;

    private String key;

    private String url;

    @JsonProperty(value = WechatConsts.MEDIA_ID)
    private String mediaId;

    @JsonProperty(value = WechatConsts.SUB_BUTTON)
    private List<Button> subButton;

    /**
     * 小程序的appid
     */
    private String appid;

    /**
     * 小程序的页面路径
     */
    private String pagepath;

    public Button() {

    }

    public Button(String type, String name, String key) {
        this(type, name, key, null, null);
    }

    public Button(String type, String name, String key, String appId, String pagePath) {
        if (StringUtil.equals(WechatConsts.VIEW, type)) {
            setUrl(key);
        } else if (StringUtil.equals(WechatConsts.VIEW_LIMITED, type) ||
                StringUtil.equals(WechatConsts.MEDIA_ID, type)) {
            setMediaId(key);

        } else if (StringUtil.equals(WechatConsts.MINIPROGRAM, type)) {
            setUrl(key);
            setAppid(appId);
            setPagepath(pagePath);
        } else {
            setKey(key);
        }
        setType(type);
        setName(name);
    }


    public static Button subButton(String subName, String type, String name, String key) {
        return subButton(subName, type, name, key, null, null);
    }

    public static Button subButton(String subName, String type, String name, String key, String appId, String pagePath) {
        Button button = new Button();
        button.setName(name);
        if (CollectionUtil.isEmpty(button.getSubButton())) {
            button.setSubButton(new LinkedList<>());
        }
        button.getSubButton().add(Button.add(type, subName, key));
        return button;
    }

    public void addSubButton(String type, String name, String key) {
        addSubButton(type, name, key, null, null);
    }

    public void addSubButton(String type, String name, String key, String appId, String pagePath) {
        if (CollectionUtil.isEmpty(getSubButton())) {
            setSubButton(new LinkedList<>());
        }
        getSubButton().add(Button.add(type, name, key, appId, pagePath));
    }


    public static Button add(String type, String name, String key) {
        return new Button(type, name, key);
    }

    public static Button add(String type, String name, String key, String appId, String pagePath) {
        return new Button(type, name, key, appId, pagePath);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public List<Button> getSubButton() {
        return subButton;
    }

    public void setSubButton(List<Button> subButton) {
        this.subButton = subButton;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public String getPagepath() {
        return pagepath;
    }

    public void setPagepath(String pagepath) {
        this.pagepath = pagepath;
    }
}
