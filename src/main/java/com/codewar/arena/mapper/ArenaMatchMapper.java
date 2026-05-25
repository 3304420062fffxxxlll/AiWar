package com.codewar.arena.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codewar.arena.entity.ArenaMatch;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArenaMatchMapper extends BaseMapper<ArenaMatch> {
}
