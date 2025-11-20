package com.jack.jackspringboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jack.jackspringboot.entity.Role0Menu;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface Role0MenuMapper extends BaseMapper<Role0Menu> {

    @Select("select menu_id from sys_role0menu where role_id = #{roleId}")
    public List<Role0Menu> getMenuByRoleId (Integer roleId);

    @Delete("delete from sys_role0menu where role_id = #{roleId}")
    int deleteByRoleId(Integer roleId);
}
