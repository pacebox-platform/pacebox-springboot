package tech.mhuang.pacebox.springboot.protocol.data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 查询对象
 *
 * @author mhuang
 * @since 1.0.0
 */

public class Page<T, Id> extends PageDTO<Id> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录
     */
    private T record;

    public T getRecord() {
        return record;
    }

    public void setRecord(T record) {
        this.record = record;
    }
}
