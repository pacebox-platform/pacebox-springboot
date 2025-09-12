package tech.mhuang.pacebox.springboot.protocol;


import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 保存记录
 *
 * @author mhuang
 * @since 1.0.0
 */
public class InsertInto<Id> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public static final String ADD = "1";
    public static final String UPDATE = "2";
    public static final String DELETE = "3";

    private Id id;

    private String reqNo;

    private String status;

    private String userId;

    private Date opDate;

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public String getReqNo() {
        return reqNo;
    }

    public void setReqNo(String reqNo) {
        this.reqNo = reqNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Date getOpDate() {
        return opDate;
    }

    public void setOpDate(Date opDate) {
        this.opDate = opDate;
    }
}
