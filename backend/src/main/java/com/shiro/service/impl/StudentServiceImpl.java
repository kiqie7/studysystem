package com.shiro.service.impl;

import com.shiro.mapper.StudentMapper;
import com.shiro.pojo.PageResult;
import com.shiro.pojo.Student;
import com.shiro.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> page(String name, Integer degree, Integer clazzId,
                                    Integer page, Integer pageSize) {
        Long total = studentMapper.count(name, degree, clazzId);
        Integer start = (page - 1) * pageSize;
        List<Student> rows = studentMapper.page(name, degree, clazzId, start, pageSize);
        return new PageResult<>(total, rows);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        if (student.getViolationCount() == null) {
            student.setViolationCount(0);
        }
        if (student.getViolationScore() == null) {
            student.setViolationScore(0);
        }
        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.violation(id, score);
    }
}
