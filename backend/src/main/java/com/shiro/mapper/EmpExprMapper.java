package com.shiro.mapper;

import com.shiro.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 员工工作经历
 */
@Mapper
public interface EmpExprMapper {

    /**
     * 批量插入工作经历
     */
    void insertBatch(List<EmpExpr> list);

    /**
     * 根据员工ID批量删除
     */
    void deleteByEmpIds(List<Integer> empIds);

    /**
     * 根据员工ID查询工作经历
     */
    List<EmpExpr> getByEmpId(Integer empId);
}
