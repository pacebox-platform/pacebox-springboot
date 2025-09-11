package tech.mhuang.pacebox.springboot.protocol.data;

/**
 * 分页DTO
 *
 * @author mhuang
 * @since 1.0.0
 */
public class PageDTO<Id> {

    /**
     * 每页行数,默认10行
     */
    Integer rows = 10;

    /**
     * 开始页数,默认从第一页开始
     */
    Integer start = 1;

    /**
     * 最后id数
     */
    private Id lastId;

    public Integer getRows() {
        return rows;
    }

    public void setRows(Integer rows) {
        this.rows = rows;
    }

    public Integer getStart() {
        return start;
    }

    public void setStart(Integer start) {
        this.start = start;
    }

    public Id getLastId() {
        return lastId;
    }

    public void setLastId(Id lastId) {
        this.lastId = lastId;
    }
}
