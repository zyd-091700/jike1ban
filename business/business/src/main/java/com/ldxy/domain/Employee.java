package com.ldxy.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private String id;
    private String ename;
    private int age;
    private String sex;
    private String phone;
    private String email;
    private String birthday;
    private String photo;
    private float salary;
    private int onduty;
    private Long pid;

    // 冗余方法保留，避免编译报错
    public void setDept(String dept) {}
    public void setName(String name) {}
    public void setGender(String gender) {}
}