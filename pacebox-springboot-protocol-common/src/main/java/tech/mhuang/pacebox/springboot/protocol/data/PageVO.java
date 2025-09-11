package tech.mhuang.pacebox.springboot.protocol.data;

import java.util.Collections;
import java.util.List;

/**
 * 分页应答
 *
 * @author mhuang
 * @since 1.0.0
 */

public class PageVO<Id, T> {

    /**
     * 总条数
     */
    private Integer totalSize;

    /**
     * 最后id数（用于大数据进行分页查询时）
     */
    private Id lastId;

    /**
     * 业务数据
     */
    private List<T> result = Collections.emptyList();

    public Integer getTotalSize() {
        return totalSize;
    }

    public void setTotalSize(Integer totalSize) {
        this.totalSize = totalSize;
    }

    public Id getLastId() {
        return lastId;
    }

    public void setLastId(Id lastId) {
        this.lastId = lastId;
    }

    public List<T> getResult() {
        return result;
    }

    public void setResult(List<T> result) {
        this.result = result;
    }
}
