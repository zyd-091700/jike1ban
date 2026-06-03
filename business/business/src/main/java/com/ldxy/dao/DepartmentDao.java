package com.ldxy.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DepartmentDao {
    // 因为 pid 是 bigint 类型，所以返回值改为 Long
    Long findDepartmentIdByName(@Param("name") String name);
}