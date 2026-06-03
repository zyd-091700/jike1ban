package com.ldxy.service;

public interface DepartmentService {
    /**
     * 根据部门名称查找部门ID
     * @param name 部门名称
     * @return 部门ID
     */
    Long findDepartmentIdByName(String name);
}
