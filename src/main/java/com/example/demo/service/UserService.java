package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.User;

// ✅ 接口继承接口，使用 extends
public interface UserService extends IService<User> {
    // 这里可以定义自定义的业务方法
}