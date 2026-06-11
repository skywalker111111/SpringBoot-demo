package com.ittao.demo_6_2.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ittao.demo_6_2.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}