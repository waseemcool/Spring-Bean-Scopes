package com.kss.learn.springbeanscope.controller;

import com.kss.learn.springbeanscope.entity.Employee;
import com.kss.learn.springbeanscope.entity.User;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//@Scope("prototype")
//@Scope("request")
@Scope("session")
public class EmployeeController {

    @Autowired
    User user;

//    @Autowired
//    Employee employee;

    public EmployeeController(){
        System.out.println("Employee Controller Initialized");
    }

//    @PostConstruct
//    public void init(){
//        System.out.println("Employee Controller Object Hashcode: " + this.hashCode() +
//                ", Employee Object Hashcode : " + employee.hashCode() +
//                ", User Object Hashcode : " + user.hashCode());
//    }

    @PostConstruct
    public void init(){
        System.out.println("Employee Controller Object Hashcode: " + this.hashCode() +
                ", User Object Hashcode : " + user.hashCode());
    }

    @GetMapping("/fetchEmployee1")
    public ResponseEntity<String> getEmployeeDetails() {
        System.out.println("Fetching Employee Details");
        return ResponseEntity.status(HttpStatus.OK).body("Ok");
    }

    @GetMapping("/signout")
    public ResponseEntity<String> signout(HttpServletRequest request) {
        System.out.println("Session Expired");
        request.getSession().invalidate();
        return ResponseEntity.status(HttpStatus.OK).body("Ok");
    }

}