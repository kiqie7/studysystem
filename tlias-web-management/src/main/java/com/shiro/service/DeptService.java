package com.shiro.service;


import com.shiro.pojo.Dept;

import java.util.List;

public interface DeptService {

    /*
    *
    * 查询所有部门
    * */


    List<Dept> findAll();

    /*
    * 根据id删除部门
    * */
    void deleteById(Integer id);



    /*
    * 新增部门
    * */
    void add(Dept dept);


    /*
    * 根据id查询部门
    * */
    Dept getById(Integer id);




    /*
    * 更新部门
    * */
    void update(Dept dept);
}
