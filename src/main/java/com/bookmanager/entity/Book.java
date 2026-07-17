package com.bookmanager.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_book")
public class Book {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    private String author;

    private String publisher;

    private BigDecimal price;

    private String isbn;

    /**
     * 分类：如 计算机、文学、历史
     */
    private String category;

    /**
     * 库存数量
     */
    private Integer stock;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
