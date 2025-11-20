package com.jack.jackspringboot.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.log.Log;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jack.jackspringboot.common.Constants;
import com.jack.jackspringboot.common.Result;
import com.jack.jackspringboot.controller.dto.UserDTO;
import com.jack.jackspringboot.entity.Menu;
import com.jack.jackspringboot.entity.Role0Menu;
import com.jack.jackspringboot.entity.User;
import com.jack.jackspringboot.exception.ServiceException;
import com.jack.jackspringboot.mapper.Role0MenuMapper;
import com.jack.jackspringboot.mapper.RoleMapper;
import com.jack.jackspringboot.mapper.UserMapper;
import com.jack.jackspringboot.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jack.jackspringboot.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Jack
 * @since 2024-03-20
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    private static  final Log LOG = Log.get();

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private Role0MenuMapper role0MenuMapper;

    @Resource
    private MenuServiceImpl menuService;


    //登录
    @Override
    public UserDTO login(UserDTO userDTO) {
        User one = getUserInfo(userDTO);

        if(one!=null){
            BeanUtil.copyProperties(one,userDTO,true);
            //设置token
            String token = TokenUtils.genToken(one.getId().toString(),one.getPassword());
            userDTO.setToken(token);
            userDTO.setId(one.getId());

            String role = one.getRole();  //ROLE_ADMIN
            userDTO.setRole(role);
            Integer roleId = roleMapper.selectByFlag(role);

            //当前角色的所有菜单id集合
            List<Role0Menu> role0Menus  = role0MenuMapper.getMenuByRoleId(roleId);
            List<Menu> menus = new ArrayList<>();
            for(Role0Menu role0Menu : role0Menus){
                menus.add(menuService.getById(role0Menu.getMenuId()));
            }
//            List<Menu> parentNode = menus.stream().filter(menu -> menu.getPid() == null).collect(Collectors.toList());
//            // 找出一级菜单的子菜单
//            for(Menu menu :parentNode){
//                //筛选出所有数据中pid=父级id的数据就是二级菜单
//                menu.setChildren(menus.stream().filter(m -> menu.getId().equals(m.getPid())).collect(Collectors.toList()));
//            }

            userDTO.setMenus(menuService.setParentAndChild(menus));

            return userDTO;
        }else{
            throw new ServiceException(Constants.CODE_600,"用户名或密码错误");
        }
    }

    //注册
    @Override
    public User register(UserDTO userDTO) {
        User one = getUserInfo(userDTO);
        if( one == null){
            one = new User();
            BeanUtil.copyProperties(userDTO,one,true);  //复制出了问题
            save(one);
        }else {
            throw new ServiceException(Constants.CODE_600,"用户已经存在");
        }
        return one;
    }

    private User getUserInfo(UserDTO userDTO){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", userDTO.getUsername());
        queryWrapper.eq("password", userDTO.getPassword());
        User one;

        try {
            one = getOne(queryWrapper);  //根据查询条件从数据库查询用户信息
        } catch (Exception e) {
            LOG.error(e);
            throw new ServiceException(Constants.CODE_500, "系统错误");
        }
        return one;

    }
//    private List<Menu> getRoleMenus(String roleFlag) {
//        Integer roldId = roleMapper.selectByFlag(role);
//        //当前角色的所有菜单id集合
//        List<Integer> menuIds = role
//
//
//
//
//
//    }


}
