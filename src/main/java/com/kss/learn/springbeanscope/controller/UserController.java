package com.kss.learn.springbeanscope.controller;

import com.kss.learn.springbeanscope.entity.Employee;
import com.kss.learn.springbeanscope.entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
//@RequestMapping("/api")
//@Scope("prototype")
//@Scope("request")
public class UserController {

//    @Autowired
//    User user;

//    public UserController(){
//        System.out.println("User Controller Initialized");
//    }
//
//    @PostConstruct
//    public void init(){
//        System.out.println("User Controller Object Hashcode: " + this.hashCode() +
//                ", User Object Hashcode : " + user.hashCode());
//    }
//
//    @GetMapping("/fetchUser1")
//    public ResponseEntity<String> getUserDetails() {
//        System.out.println("Fetching User Details");
//        return ResponseEntity.status(HttpStatus.OK).body("Ok");
//    }

}