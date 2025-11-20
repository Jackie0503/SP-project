package com.jack.jackspringboot.service;

import com.jack.jackspringboot.controller.dto.UserDTO;
import com.jack.jackspringboot.entity.Menu;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Jack
 * @since 2024-08-04
 */
public interface IMenuService extends IService<Menu> {
     List<Menu> setParentAndChild(List<Menu> menus);

}
