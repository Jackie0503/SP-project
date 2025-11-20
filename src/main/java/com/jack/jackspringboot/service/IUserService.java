package com.jack.jackspringboot.service;

import com.jack.jackspringboot.controller.dto.UserDTO;
import com.jack.jackspringboot.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Jack
 * @since 2024-03-20
 */
public interface IUserService extends IService<User> {

   UserDTO login(UserDTO userDTO);

    User register(UserDTO userDTO);
}
