package com.ldxy.vo;

import com.ldxy.domain.Employee;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class EmployeeVo extends Employee {
    private String departmentName;

    public EmployeeVo(String id, String ename, int age, String sex, String phone, String email, String birthday, String photo, float salary, int onduty, Long pid, String dname) {
        super(id, ename, age, sex, phone, email, birthday, photo, salary, onduty, pid);
        this.departmentName = dname;
    }

    @Override
    public String toString() {
        return super.toString() + "," + departmentName;
    }
}