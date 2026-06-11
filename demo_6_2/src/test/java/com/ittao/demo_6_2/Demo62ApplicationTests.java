package com.ittao.demo_6_2;

import com.baomidou.mybatisplus.core.toolkit.Assert;
import com.ittao.demo_6_2.entity.User;
import com.ittao.demo_6_2.mapper.UserMapper;
import com.ittao.demo_6_2.service.UserService;
import com.ittao.demo_6_2.util.RedisUtil;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Demo62ApplicationTests {

    @Autowired
    private UserMapper userMapper;
    @Resource
    private UserService userService;
    @Resource
    private RedisUtil redisUtil;

    @Test
    void contextLoads() {
        System.out.println(("----- selectAll method test ------"));
        List<User> userList = userMapper.selectList(null);
        Assert.isTrue(5 == userList.size(), "");
        userList.forEach(System.out::println);
    }

    @Test
    void contestService(){
        List<User> userList=userService.list();
        userList.forEach(System.out::println);
    }

    @Test
    void contextRedis(){
        List<User> userList=userService.list();
        redisUtil.set("userList",userList);
    }
}
