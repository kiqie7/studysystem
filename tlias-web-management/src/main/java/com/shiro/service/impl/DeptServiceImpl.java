package com.shiro.service.impl;

import com.shiro.mapper.DeptMapper;
import com.shiro.pojo.Dept;
import com.shiro.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;


    @Override
    public List<Dept> findAll() {

        return deptMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    @Override
    public void add(Dept dept) {
        //1.补全数据create_time,update_time
        dept.setCreateTime(java.time.LocalDateTime.now());
        dept.setUpdateTime(java.time.LocalDateTime.now());
        //2.调用mapper接口方法
        deptMapper.add(dept);
        
    }

    @Override
    public Dept getById(Integer id) {

        return deptMapper.getById(id);
    }

    @Override
    public void update(Dept dept) {
        //1.补全数据update_time
        dept.setUpdateTime(java.time.LocalDateTime.now());
        //2.调用mapper接口方法
        deptMapper.update(dept);
    }

}
