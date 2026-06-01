package com.shiro.controller;

import com.shiro.pojo.Emp;
import com.shiro.pojo.PageResult;
import com.shiro.pojo.Result;
import com.shiro.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 员工管理
 */
@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 条件分页查询员工
     */
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender, String begin, String end) {
        log.info("条件分页查询员工: page={}, pageSize={}, name={}, gender={}, begin={}, end={}",
                page, pageSize, name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(name, gender, begin, end, page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("批量删除员工: ids={}", ids);
        empService.deleteByIds(ids);
        return Result.success();
    }

    /**
     * 新增员工
     */
    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("新增员工: {}", emp);
        empService.add(emp);
        return Result.success();
    }

    /**
     * 根据ID查询员工
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询员工: id={}", id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    /**
     * 修改员工
     */
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工: {}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询全部员工
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询全部员工");
        List<Emp> empList = empService.list();
        return Result.success(empList);
    }

    /**
     * 职位统计
     */
    @GetMapping("/statJob")
    public Result statJob() {
        log.info("职位统计");
        List<Map<String, Object>> data = empService.statJob();
        return Result.success(data);
    }

    /**
     * 性别统计
     */
    @GetMapping("/statGender")
    public Result statGender() {
        log.info("性别统计");
        List<Map<String, Object>> data = empService.statGender();
        return Result.success(data);
    }
}
