package tech.mhuang.pacebox.springboot.core.entity;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import tech.mhuang.pacebox.core.util.ObjectUtil;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Map;

/**
 * 请求封装类.
 *
 * @author zhangxh, mhuang
 * @since 1.0.0
 */
public class RequestModel<T> implements Serializable {

    /**
     * 类型
     */
    private Type type;

    /**
     * 请求类型,默认POST请求
     *
     * @since 1.0.0
     */
    private HttpMethod method = HttpMethod.POST;

    /**
     * 返回类型.
     *
     * @since 1.0.0
     */
    private ParameterizedTypeReference<T> typeReference;

    /**
     * 媒体类型,默认json
     */
    private MediaType mediaType = MediaType.APPLICATION_JSON;
    /**
     * 服务器地址
     */
    private String url;
    /**
     * 后缀地址
     */
    private String sufUrl;

    /**
     * 传递的header
     *
     * @since 1.0.0
     */
    private Map<String, String> headerParamMap = Collections.emptyMap();

    /**
     * 请求的参数
     */
    private Object params;

    protected RequestModel() {
        Type superClass = getClass().getGenericSuperclass();
        if (superClass instanceof ParameterizedType parameterizedType) {
            this.type = parameterizedType.getActualTypeArguments()[0];
            typeReference = ParameterizedTypeReference.forType(type);
        }
        if (ObjectUtil.isEmpty(typeReference)) {
            typeReference = new ParameterizedTypeReference<>() {
            };
        }
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public HttpMethod getMethod() {
        return method;
    }

    public void setMethod(HttpMethod method) {
        this.method = method;
    }

    public ParameterizedTypeReference<T> getTypeReference() {
        return typeReference;
    }

    public void setTypeReference(ParameterizedTypeReference<T> typeReference) {
        this.typeReference = typeReference;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getSufUrl() {
        return sufUrl;
    }

    public void setSufUrl(String sufUrl) {
        this.sufUrl = sufUrl;
    }

    public Map<String, String> getHeaderParamMap() {
        return headerParamMap;
    }

    public void setHeaderParamMap(Map<String, String> headerParamMap) {
        this.headerParamMap = headerParamMap;
    }

    public Object getParams() {
        return params;
    }

    public void setParams(Object params) {
        this.params = params;
    }
}