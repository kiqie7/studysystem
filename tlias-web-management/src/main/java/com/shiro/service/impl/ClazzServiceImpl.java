package com.shiro.service.impl;

import com.shiro.mapper.ClazzMapper;
import com.shiro.pojo.Clazz;
import com.shiro.pojo.PageResult;
import com.shiro.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> page(String name, String begin, String end, Integer page, Integer pageSize) {
        Long total = clazzMapper.count(name, begin, end);
        Integer start = (page - 1) * pageSize;
        List<Clazz> rows = clazzMapper.page(name, begin, end, start, pageSize);
        return new PageResult<>(total, rows);
    }

    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> list() {
        return clazzMapper.list();
    }
}
