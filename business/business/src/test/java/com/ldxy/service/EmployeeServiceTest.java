package com.ldxy.service;

import com.ldxy.domain.Employee;
import com.ldxy.serviceImpl.EmployeeServiceImpl;
import com.ldxy.vo.EmployeeVo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.List;

@SpringBootTest
public class EmployeeServiceTest {

    @Autowired
    private EmployeeServiceImpl employeeService;

    @Test
    public void findEmployees() throws IOException {
        Employee employee = new Employee();
        List<EmployeeVo> list = employeeService.findEmployee(employee);
        System.out.println(list);
    }
}
