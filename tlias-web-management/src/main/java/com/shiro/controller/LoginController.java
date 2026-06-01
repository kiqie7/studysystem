package com.shiro.controller;

import com.shiro.pojo.Emp;
import com.shiro.pojo.LoginInfo;
import com.shiro.pojo.Result;
import com.shiro.service.EmpService;
import com.shiro.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;

    @PostMapping("/login")
    public Result login(@RequestBody Emp emp) {
        log.info("员工登录: username={}", emp.getUsername());
        Emp loginEmp = empService.login(emp.getUsername(), emp.getPassword());
        if (loginEmp == null) {
            return Result.error("用户名或密码错误");
        }
        // 生成JWT令牌
        String token = JwtUtils.generateToken(Map.of("id", loginEmp.getId(), "username", loginEmp.getUsername()));
        LoginInfo loginInfo = new LoginInfo(loginEmp.getId(), loginEmp.getUsername(), loginEmp.getName(), token);
        return Result.success(loginInfo);
    }
}
