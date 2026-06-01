package com.shiro.service.impl;

import com.shiro.mapper.EmpExprMapper;
import com.shiro.mapper.EmpMapper;
import com.shiro.pojo.Emp;
import com.shiro.pojo.EmpExpr;
import com.shiro.pojo.PageResult;
import com.shiro.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(String name, Integer gender, String begin, String end,
                                Integer page, Integer pageSize) {
        Long total = empMapper.count(name, gender, begin, end);
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.page(name, gender, begin, end, start, pageSize);
        return new PageResult<>(total, rows);
    }

    @Transactional
    @Override
    public void deleteByIds(List<Integer> ids) {
        //1. 删除员工基本信息
        empMapper.deleteByIds(ids);
        //2. 删除员工工作经历
        empExprMapper.deleteByEmpIds(ids);
    }

    @Transactional
    @Override
    public void add(Emp emp) {
        //1. 补全基础数据
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        if (emp.getPassword() == null || emp.getPassword().isEmpty()) {
            emp.setPassword("123456");
        }

        //2. 插入员工基本信息
        empMapper.insert(emp);

        //3. 批量插入工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
            }
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public Emp getById(Integer id) {
        Emp emp = empMapper.getById(id);
        if (emp != null) {
            List<EmpExpr> exprList = empExprMapper.getByEmpId(id);
            emp.setExprList(exprList);
        }
        return emp;
    }

    @Transactional
    @Override
    public void update(Emp emp) {
        //1. 补全时间
        emp.setUpdateTime(LocalDateTime.now());

        //2. 更新员工基本信息
        empMapper.update(emp);

        //3. 删除旧工作经历，新增新工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            empExprMapper.deleteByEmpIds(List.of(emp.getId()));
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
            }
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public List<Emp> list() {
        return empMapper.list();
    }

    @Override
    public List<Map<String, Object>> statJob() {
        return empMapper.statJob();
    }

    @Override
    public List<Map<String, Object>> statGender() {
        return empMapper.statGender();
    }

    @Override
    public Emp login(String username, String password) {
        List<Emp> emps = empMapper.list();
        for (Emp emp : emps) {
            if (emp.getUsername().equals(username) && emp.getPassword().equals(password)) {
                return emp;
            }
        }
        return null;
    }
}
