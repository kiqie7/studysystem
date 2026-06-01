package com.shiro.service;

import com.shiro.pojo.PageResult;
import com.shiro.pojo.Student;

import java.util.List;

public interface StudentService {

    PageResult<Student> page(String name, Integer degree, Integer clazzId, Integer page, Integer pageSize);

    void deleteByIds(List<Integer> ids);

    void add(Student student);

    Student getById(Integer id);

    void update(Student student);

    void violation(Integer id, Integer score);
}
