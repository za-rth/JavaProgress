package com.example.demo;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
@SpringBootApplication
public class HomeController{

    @GetMapping
    public String HomeController(){
        
        return "index";
    }
}