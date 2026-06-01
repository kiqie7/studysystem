package com.shiro.service;

import com.shiro.pojo.Clazz;
import com.shiro.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    PageResult<Clazz> page(String name, String begin, String end, Integer page, Integer pageSize);

    void deleteById(Integer id);

    void add(Clazz clazz);

    Clazz getById(Integer id);

    void update(Clazz clazz);

    List<Clazz> list();
}
