package com.ldxy.service;

import com.ldxy.domain.Employee;
import com.ldxy.vo.EmployeeVo;

import java.util.List;

public interface EmployeeService {
    List<EmployeeVo> findEmployee(Employee employee);
    void saveEmployee(EmployeeVo employeeVo);
    void saveEmployees(List<EmployeeVo> employeeVos);
    List<EmployeeVo> findEmployeesByDeptName(String deptName);
    void removeEmployeeById(String id);
    void modifyEmployee(Employee employee);
}