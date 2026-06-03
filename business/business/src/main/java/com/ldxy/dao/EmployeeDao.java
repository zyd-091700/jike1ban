package com.ldxy.dao;

import com.ldxy.domain.Employee;
import com.ldxy.vo.EmployeeVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmployeeDao {
    List<EmployeeVo> selectEmployee(Employee employee);
    int insertEmployee(EmployeeVo vo);
    int deleteEmployeeById(String id);
    int updateEmployee(Employee employee);

    void batchInsertEmployees(List<EmployeeVo> employeeVos);

    List<EmployeeVo> selectEmployeesByDeptName(String deptName);
}