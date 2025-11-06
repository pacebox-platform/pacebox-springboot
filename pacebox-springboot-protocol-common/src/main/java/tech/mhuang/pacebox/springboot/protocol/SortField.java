package tech.mhuang.pacebox.springboot.protocol;

import java.io.Serializable;

/**
 * 排序
 *
 * @author mhuang
 * @since 2020.0.2.3
 */
public class SortField implements Serializable {

    public static final String ORDER_ASC = "asc";
    public static final String ORDER_DESC = "desc";

    public SortField() {

    }

    public SortField(String field, String order) {
        this.field = field;
        this.order = order;
    }

    /**
     * 字段名
     */
    private String field;

    /**
     * 顺序。一般是asc desc
     */
    private String order;

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = order;
    }
}
