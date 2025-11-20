package com.jack.jackspringboot.controller.dto;


import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.jack.jackspringboot.entity.Menu;
import lombok.Data;

import java.util.List;


/**
 *
 * 接收前端登录请求的参数
 */
@Data
public class UserDTO {  //要序列化


    private Integer id;
    @Alias("用户名")
    private String username;
    @Alias("密码")
    private String password;
    @Alias("昵称")
    private String nickname;
    @Alias("头像")
    private String avatarUrl;

    private String token;

    private String role;
    private List<Menu> menus;


}
