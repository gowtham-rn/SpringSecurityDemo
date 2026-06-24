package com.example.Springsecurity.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String Home(HttpServletRequest request){
        return "Welcome to Home Page "+ request.getSession().getId();
    }

    @GetMapping("/hello")
    public String Hello(){
        return "Hello, This is Gowtham";
    }

    @GetMapping("/about")
    public String aboutUs(){
        return "This is SpringBoot";
    }
}
