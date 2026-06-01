package com.shiro.mapper;

import com.shiro.pojo.Clazz;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    List<Clazz> page(String name, String begin, String end, Integer start, Integer pageSize);

    Long count(String name, String begin, String end);

    List<Clazz> list();

    Clazz getById(Integer id);

    void insert(Clazz clazz);

    void update(Clazz clazz);

    void deleteById(Integer id);
}
