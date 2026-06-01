package com.shiro.service;

import com.shiro.pojo.Emp;
import com.shiro.pojo.PageResult;

import java.util.List;
import java.util.Map;

public interface EmpService {

    /**
     * 条件分页查询
     */
    PageResult<Emp> page(String name, Integer gender, String begin, String end,
                         Integer page, Integer pageSize);

    /**
     * 批量删除员工
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 新增员工（含工作经历）
     */
    void add(Emp emp);

    /**
     * 根据ID查询员工（含工作经历）
     */
    Emp getById(Integer id);

    /**
     * 修改员工（含工作经历）
     */
    void update(Emp emp);

    /**
     * 查询全部员工
     */
    List<Emp> list();

    /**
     * 职位统计
     */
    List<Map<String, Object>> statJob();

    /**
     * 性别统计
     */
    List<Map<String, Object>> statGender();

    /**
     * 登录
     */
    Emp login(String username, String password);
}
