package com.codewar.arena.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codewar.arena.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
