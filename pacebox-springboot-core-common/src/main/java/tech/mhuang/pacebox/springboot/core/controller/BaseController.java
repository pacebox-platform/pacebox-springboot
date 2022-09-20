package tech.mhuang.pacebox.springboot.core.controller;

/**
 * 通用控制层
 *
 * @author mhuang
 * @since 1.0.0
 */
public abstract class BaseController {

    /**
     * 页面跳转
     *
     * @param url 跳转的url
     * @return string
     */
    public String redirect(String url) {
        //节省开支
        return new StringBuilder(url.length() + 10).append("redirect").append(url).toString();
    }
}
