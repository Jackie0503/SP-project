package com.jack.jackspringboot.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@TableName("sys_role0menu")
@Data  //所有的构造方法包括全参构造 无参构造
public class Role0Menu {
    private Integer roleId;
    private Integer menuId;

}
