package com.shiro.mapper;

import com.shiro.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> page(String name, Integer degree, Integer clazzId, Integer start, Integer pageSize);

    Long count(String name, Integer degree, Integer clazzId);

    Student getById(Integer id);

    void insert(Student student);

    void update(Student student);

    void deleteByIds(List<Integer> ids);

    void violation(Integer id, Integer score);
}
