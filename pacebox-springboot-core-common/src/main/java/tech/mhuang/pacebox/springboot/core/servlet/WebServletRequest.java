package tech.mhuang.pacebox.springboot.core.servlet;

import javax.servlet.http.HttpServletRequest;

/**
 * 扩展添加header接口
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface WebServletRequest extends HttpServletRequest {

    void putHeader(String name, String value);
}
