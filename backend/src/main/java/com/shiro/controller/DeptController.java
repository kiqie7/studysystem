package com.shiro.controller;


import com.shiro.pojo.Dept;
import com.shiro.pojo.Result;
import com.shiro.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;

    /*
    * 获取所有部门信息
    * */
    @GetMapping
    public Result list() {
        List<Dept> deptList = deptService.findAll();
        log.info("查询部门列表");
        return Result.success(deptList);
    }

    /*
    *
    * 根据ids删除部门信息
    * */
    @DeleteMapping
    public Result delete(@RequestParam Integer id) {
        log.info("根据id删除部门: id={}", id);
        deptService.deleteById(id);
        return Result.success();
    }


    /*
    * 新增部门
    * */
    @PostMapping

    /*
    使用@RequestBody注解将请求体中的JSON数据转换为Dept对象。这样，前端发送的JSON数据就会被自动解析并封装到Dept对象中，方便后续的处理。
    * */
    public Result add(@RequestBody Dept dept) {
        log.info("新增部门: {}", dept);
        deptService.add(dept);
        return Result.success();
    }

    /*
    * 根据id查部门
    * */
    @GetMapping("/{id}")
    public Result getinfo(@PathVariable Integer id) {
        log.info("根据id查询部门: id={}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }


    /*
    * 根据id更新部门
    * */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info("更新部门: {}", dept);
        deptService.update(dept);
        return Result.success();
    }
}
