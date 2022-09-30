package tech.mhuang.pacebox.springboot.protocol.data;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 分页DTO
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
public class PageDTO {

    @ApiModelProperty(value = "每页行数,默认10行")
    Integer rows = 10;

    @ApiModelProperty(value = "开始页数,默认从第一页开始")
    Integer start = 1;

    @ApiModelProperty(value = "最后id数")
    private String lastId;
}
