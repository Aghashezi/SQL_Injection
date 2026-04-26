package com.example.SQL_Injection.Controller;

import com.example.SQL_Injection.Entity.User;
import com.example.SQL_Injection.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sqlInjection")
public class Usercontroller {

    @Autowired
    private UserService userService;

    @PostMapping
    public List<User> getUserDetails(@RequestBody User name){
        return userService.findByUserName(name.getUserName());
    }

    @PostMapping("/jpa")
    public List<User> findAllUsersByUserName(@RequestBody User name){
        return userService.findAllUsersByUserName(name.getUserName());
    }

    @PostMapping("/jpa/native")
    public List<User> findAllUsersByUserNameNative(@RequestBody User name){
        return userService.findAllUsersByUserNameNative(name.getUserName());
    }

    @PostMapping("/jpa/store")
    public List<User> findAllUsersByUser(@RequestBody User name){
        return userService.findByUserName(name.getUserName());
    }

    @PostMapping("/native")
    public List<User> findNativeUsers(@RequestBody User name){
        return userService.findByNativeEmployee(name.getUserName());
    }
}
