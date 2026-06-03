package com.ldxy.serviceImpl;

import com.ldxy.dao.DepartmentDao;
import com.ldxy.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public Long findDepartmentIdByName(String name) {
        return departmentDao.findDepartmentIdByName(name);
    }
}