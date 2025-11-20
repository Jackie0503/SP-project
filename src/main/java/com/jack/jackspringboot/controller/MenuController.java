package com.jack.jackspringboot.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jack.jackspringboot.common.Constants;
import com.jack.jackspringboot.common.Result;
import com.jack.jackspringboot.entity.Dict;
import com.jack.jackspringboot.mapper.DictMapper;
import com.jack.jackspringboot.mapper.Role0MenuMapper;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.jack.jackspringboot.service.IMenuService;
import com.jack.jackspringboot.entity.Menu;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Jack
 * @since 2024-08-04
 */
@RestController
@RequestMapping("/menu")
public class MenuController {

    @Resource
    private IMenuService menuService;

    @Resource
    private DictMapper dictMapper;


    //新增和修改
    @PostMapping
    public boolean save(@RequestBody Menu menu){
        return menuService.saveOrUpdate(menu);
    }

    //根据id删除数据
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Integer id){
        return menuService.removeById(id); //userMapper.deleteById(id);
    }

    //查询所有数据
    @GetMapping("/")
    public Result index(@RequestParam(defaultValue = "") String name){
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        if(!"".equals(name)){
            queryWrapper.like("name",name);
        }
        List<Menu> all = menuService.list(queryWrapper); //userMapper.findAll();
        //找出Pid为null的一级菜单d
        List<Menu> parentNode = all.stream().filter(menu -> menu.getPid() == null).collect(Collectors.toList());
        // 找出一级菜单的子菜单
        for(Menu menu :parentNode){
            //筛选出所有数据中pid=父级id的数据就是二级菜单
            menu.setChildren(all.stream().filter(m -> menu.getId().equals(m.getPid())).collect(Collectors.toList()));
        }
        return Result.success(parentNode);
    }

    //删除一组用户数据
    @DeleteMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids){ // [1,2,3]
            return menuService.removeByIds(ids);   //userMapper.deleteById(id);
    }

    //根据id查询
    @GetMapping("/{id}")
    public Menu findOne(@PathVariable Integer id) {
        return menuService.getById(id);
    }

    @PostMapping("/ids")
    public List<Menu> findAll(@RequestBody List<Integer> ids) {
        List<Menu> listMenu;
        listMenu = menuService.listByIds(ids);
        return listMenu;
    }

    @PostMapping("/sethierarchical")
    public List<Menu> setPAndC(@RequestBody List<Menu> menus) {
        return menuService.setParentAndChild(menus);
    }


    //分页查询
    @GetMapping("/page")
    public Page<Menu> findPage(@RequestParam Integer pageNum,
                               @RequestParam Integer pageSize,
                               @RequestParam String name) {
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        if(!"".equals(name)){
            queryWrapper.like("name",name);
        }
        return menuService.page(new Page<>(pageNum, pageSize),queryWrapper);
    }

    @GetMapping("/icons")
    public Result getIcons() {
        QueryWrapper<Dict> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", Constants.DICT_TYPE_ICON);
        return Result.success(dictMapper.selectList(queryWrapper));
    }

}
