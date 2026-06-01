package com.shiro.mapper;

import com.shiro.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 员工信息
 */
@Mapper
public interface EmpMapper {

    /**
     * 条件分页查询
     */
    List<Emp> page(String name, Integer gender, String begin, String end,
                   Integer start, Integer pageSize);

    /**
     * 条件查询总记录数
     */
    Long count(String name, Integer gender, String begin, String end);

    /**
     * 查询全部员工
     */
    List<Emp> list();

    /**
     * 根据ID查询员工
     */
    Emp getById(Integer id);

    /**
     * 批量删除员工
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 新增员工
     */
    void insert(Emp emp);

    /**
     * 更新员工
     */
    void update(Emp emp);

    /**
     * 职位统计
     */
    List<Map<String, Object>> statJob();

    /**
     * 性别统计
     */
    List<Map<String, Object>> statGender();
}
