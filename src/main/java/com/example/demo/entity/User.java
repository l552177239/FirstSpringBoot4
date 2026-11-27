package com.example.demo.entity;

import cn.dev33.satoken.json.SaJsonType;
import com.baomidou.mybatisplus.annotation.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/* @Data 修饰符作用是自动生成 getter、setter、toString、equalsAndHashCode、RequiredArgsConstructor */
@Data
/* @TableName 修饰符作用是告诉mybatis-plus这个类对应数据库的表名 */
@TableName("`user`")
/* @NoArgsConstructor 修饰符作用是自动生成无参构造函数 */
@NoArgsConstructor
/* @AllArgsConstructor 修饰符作用是自动生成全参构造函数 */
@AllArgsConstructor
public class User implements SaJsonType {
    /* @TableId 修饰符作用是告诉mybatis-plus这个字段是数据库的主键，type = IdType.AUTO 修饰符作用是告诉mybatis-plus这个字段的主键生成策略是自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Integer age;
    private String email;
    /* 创建时间 @TableField 修饰符作用是告诉mybatis-plus这个字段不是数据库的字段，不要去映射，是自己加的，方便以后扩展 */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    // JsonFormat 修饰符作用是告诉 Jackson 这个字段需要格式化，pattern = "yyyy-MM-dd HH:mm:ss" 修饰符作用是告诉 Jackson 这个字段的格式
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
