package com.jack.jackspringboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jack.jackspringboot.common.Constants;
import com.jack.jackspringboot.entity.Role0Menu;
import com.jack.jackspringboot.exception.ServiceException;
import com.jack.jackspringboot.mapper.Role0MenuMapper;
import com.jack.jackspringboot.mapper.RoleMapper;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import com.jack.jackspringboot.service.IRoleService;
import com.jack.jackspringboot.entity.Role;


import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Jack
 * @since 2024-08-01
 */
@RestController
@RequestMapping("/role")
public class RoleController {

    @Resource
    private IRoleService roleService;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private Role0MenuMapper role0MenuMapper;

    //根据role_flag查询role_id
    @GetMapping("/flag")
    public Integer getRoleIdByFlag(@RequestParam String flag){
        return roleMapper.selectByFlag(flag);
    }


    //新增和修改
    @PostMapping
    public boolean save(@RequestBody Role role){
        return roleService.saveOrUpdate(role);
    }

    //根据id删除数据
    @DeleteMapping("/{id}")
    public int delete(@PathVariable Integer id){
        return role0MenuMapper.deleteById(id); //userMapper.deleteById(id);

    }

    //查询所有数据
    @GetMapping("/")
    public List<Role> index(){
        List<Role> all = roleService.list(); //userMapper.findAll();
        return all;
    }

    //根据当前角色的Id查询绑定的菜单列表
    @GetMapping("/query")
    public List<Integer> queryRole0Menu(@RequestParam Integer roleId) {
        List<Role0Menu> role0Menus;
        role0Menus = role0MenuMapper.getMenuByRoleId(roleId);
                                                                               //问题出现在这里，用Mapper.xml执行sql查询语句，
                                                                               // 返回Role0Menu对象集合,在navicat执行mysql查询时，
                                                                               // 查询结果是没问题的
        List<Integer> menuIds = new ArrayList<>();
        for(Role0Menu role0Menu:role0Menus){
            System.out.println(role0Menu.getMenuId());
            menuIds.add(role0Menu.getMenuId());
        }
        return menuIds;
    }


    /**
     *绑定角色和菜单的关系
     * @param roleId
     * @param menuIds
     * @return,mnm,h
     */
    @PostMapping("/Role0Menu/{roleId}")
    public boolean updateRole0Menu(@PathVariable Integer roleId,@RequestBody List<Integer> menuIds){
        for(Integer menuId: menuIds){
            System.out.println(menuId);
        }

        QueryWrapper<Role0Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("roleId",roleId);
        role0MenuMapper.deleteByRoleId(roleId);
        Role0Menu role0Menu = new Role0Menu();
        for(Integer menuId: menuIds){
            role0Menu.setRoleId(roleId);
            role0Menu.setMenuId(menuId);
            if(role0MenuMapper.insert(role0Menu)==0){
                throw new ServiceException(Constants.CODE_600,"用户菜单列表插入失败");
            }
        }
        return true;

    }



    //删除一组用户数据
    @DeleteMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids){ // [1,2,3]
            return roleService.removeByIds(ids);   //userMapper.deleteById(id);
    }


    //根据id查询
    @GetMapping("/{id}")
    public Role findOne(@PathVariable Integer id) {
        return roleService.getById(id);
    }

    //分页查询
    @GetMapping("/page")
    public Page<Role> findPage(@RequestParam Integer pageNum,
                                @RequestParam Integer pageSize,
                                @RequestParam String name) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        //queryWrapper.orderByDesc("id");
        if(!"".equals(name)){
            queryWrapper.like("name",name);
        }
        return roleService.page(new Page<>(pageNum, pageSize),queryWrapper);

    }
}
