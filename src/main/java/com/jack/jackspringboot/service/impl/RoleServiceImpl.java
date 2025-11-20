package com.jack.jackspringboot.service.impl;

import  com.jack.jackspringboot.entity.Role;
import com.jack.jackspringboot.mapper.Role0MenuMapper;
import com.jack.jackspringboot.mapper.RoleMapper;
import com.jack.jackspringboot.service.IRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Jack
 * @since 2024-08-01
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {

    @Resource
    private Role0MenuMapper role0MenuMapper;

//    @Override
//    public void setRoleMenu(Integer roleId, List<Integer> menuIds) {
//        QueryWrapper<Role0Menu> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("roleId",roleId);
//        role0MenuMapper.delete(queryWrapper);
//
//        //先删除当前角色Id所有的绑定关系
//        role0MenuMapper.deleteById(roleId);
//
//        List<Integer> parentNode = menuIds.stream().map(menuId ->menuId).collect(Collectors.toList());
//
//        //把当前传过来的ids数组绑定到当前这个角色id上去
//
//
//    }
}
