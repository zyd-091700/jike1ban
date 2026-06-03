package com.ldxy.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("user")
public class UserController {
    @RequestMapping("login")
    public String login() {return "欢迎大家访问本小站";}
}
