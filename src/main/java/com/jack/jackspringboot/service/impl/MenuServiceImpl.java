package com.jack.jackspringboot.service.impl;


import com.jack.jackspringboot.entity.Menu;
import com.jack.jackspringboot.exception.ServiceException;
import com.jack.jackspringboot.mapper.MenuMapper;
import com.jack.jackspringboot.service.IMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Jack
 * @since 2024-08-04
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {
    @Override
    public List<Menu> setParentAndChild(List<Menu> menus) {
        List<Menu> parentNode = menus.stream().filter(menu -> menu.getPid() == null).collect(Collectors.toList());
        // 找出一级菜单的子菜单
        for(Menu menu :parentNode){
            //筛选出所有数据中pid=父级id的数据就是二级菜单
            menu.setChildren(menus.stream().filter(m -> menu.getId().equals(m.getPid())).collect(Collectors.toList()));
        }
        return parentNode;
    }

}
