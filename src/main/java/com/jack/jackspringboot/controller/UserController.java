package com.jack.jackspringboot.controller;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jack.jackspringboot.common.Constants;
import com.jack.jackspringboot.common.Result;
import com.jack.jackspringboot.controller.dto.UserDTO;
import com.jack.jackspringboot.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;


import com.jack.jackspringboot.service.IUserService;
import com.jack.jackspringboot.entity.User;


import org.springframework.web.bind.annotation.RestController;  //返回jason xml数据
import org.springframework.stereotype.Controller;  //返回视图   Controller+注解 = RestController
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Jack
 * @since 2024-03-20
 */
@RestController
@RequestMapping("/user")
public class UserController {

//    @Value("${files.upload.path}")
//    private String fileUploadPath;

    @Resource
    private IUserService userService;

    //登录
    @PostMapping("/login")
    public Result login(@RequestBody UserDTO userDTO){    //@RequestBody可以接受前端传过来的jason转成后端的java对象
        String username = userDTO.getUsername();
        String password = userDTO.getPassword();
        if(StrUtil.isBlank(username)  || StrUtil.isBlank(password)){
            return Result.error(Constants.CODE_400,"参数不足");
        }
        UserDTO dto = userService.login(userDTO);
        return Result.success(dto);
    }

    //注册
    @PostMapping("/register")
    public Result register(@RequestBody UserDTO userDTO){
        String username = userDTO.getUsername();
        String password = userDTO.getPassword();
        if(StrUtil.isBlank(username)  || StrUtil.isBlank(password)){
            return Result.error(Constants.CODE_400,"参数不足");
        }
        return Result.success(userService.register(userDTO));
    }

    //新增和修改
    @PostMapping
    public boolean save(@RequestBody User user){
        return userService.saveOrUpdate(user);
    }

    //根据id删除数据
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id){
        return userService.removeById(id); //userMapper.deleteById(id);

    }
//
    //查询所有数据
    @GetMapping("/")
    public List<User> index(){
        List<User> all = userService.list();//userMapper.findAll();
        return all;

    }

    /**
     *
     * 导出接口
     */
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        //从数据库查询所有数据
        List<User> list = userService.list();
        //通过工具创建writer 写出到磁盘路径 ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/用户信息.xlxs");
        //在内存内操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);
        //自定义标题别名
//        writer.addHeaderAlias("username","用户名");
//        writer.addHeaderAlias("password","密码");
//        writer.addHeaderAlias("nickname","昵称");
//        writer.addHeaderAlias("email","邮箱");
//        writer.addHeaderAlias("phone","电话");
//        writer.addHeaderAlias("address","地址");
//        writer.addHeaderAlias("createTime","创建时间");
//        writer.addHeaderAlias("avatarUrl","头像");


        //一次性写出所有list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list,true);

        //设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("用户信息","UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out,true);
        out.close();
        writer.close();

        //从数据库查询所有数据
    }


    /**
     *
     * excel 导入
     * @param file
     * @return
     */
    @PostMapping("/import")
    public void imp(MultipartFile file)throws Exception{
        InputStream inputStream  = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        List<User> list = reader.readAll(User.class);
        //List<User> list = reader.read(0,1,User.class);
        userService.saveBatch(list);
//        Map<String,String> map = new HashMap<>();
//        map.put("username","用户名");
//        map.put("password","密码");
//        ......
//        reader.setHeaderAlias(map);
    }

    //删除一组用户数据
    @DeleteMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids){ // [1,2,3]
            return userService.removeByIds(ids);   //userMapper.deleteById(id);
    }


    //根据id查询
    @GetMapping("/{id}")
    public User findOne(@PathVariable Integer id) {
        return userService.getById(id);

    }

    //根据用户名查询
    @GetMapping("/username")
    public User findOne(@RequestParam(defaultValue = "") String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);
        User user =userService.getOne(queryWrapper);
        return user;
    }


    //分页查询
    @GetMapping("/page")
    public Page<User> findPage(@RequestParam Integer pageNum,
                               @RequestParam Integer pageSize,
                               @RequestParam(defaultValue = "") String username,
                               @RequestParam(defaultValue = "") String email,
                               @RequestParam(defaultValue = "") String address) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        //queryWrapper.orderByDesc("id");
        if(!"".equals(username)){
            queryWrapper.like("username",username);
        }
        if(!"".equals(email)){
            queryWrapper.like("email",email);
        }
        if(!"".equals(address)){
            queryWrapper.like("address",address);
        }

        //获取当前用户信息
        User currentUser = TokenUtils.getCurrentUser();
        System.out.println("获取当前用户信息===================================== " + currentUser.getNickname());

        return userService.page(new Page<>(pageNum, pageSize),queryWrapper);
    }




}
