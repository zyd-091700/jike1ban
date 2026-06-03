package com.ldxy.serviceImpl;

import com.ldxy.dao.EmployeeDao;
import com.ldxy.domain.Employee;
import com.ldxy.service.EmployeeService;
import com.ldxy.vo.EmployeeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Override
    public List<EmployeeVo> findEmployee(Employee employee) {
        return employeeDao.selectEmployee(employee);
    }

    @Override
    public void saveEmployee(EmployeeVo employeeVo) {
        employeeDao.insertEmployee(employeeVo);
    }

    @Override
    public void saveEmployees(List<EmployeeVo> employeeVos) {
        employeeDao.batchInsertEmployees(employeeVos);
    }

    @Override
    public List<EmployeeVo> findEmployeesByDeptName(String deptName) {
        return employeeDao.selectEmployeesByDeptName(deptName);
    }

    @Override
    public void removeEmployeeById(String id) {
        employeeDao.deleteEmployeeById(id);
    }

    @Override
    public void modifyEmployee(Employee employee) {
        employeeDao.updateEmployee(employee);
    }
}