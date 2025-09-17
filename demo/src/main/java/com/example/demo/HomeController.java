package com.example.demo;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;

import org.springframework.web.bind.annotation.GetMapping;
@SpringBootApplication
public class HomeController{

    @GetMapping(value="/", produces= MediaType.TEXT_PLAIN_VALUE)
    public String HomeController(){
        return "Home Page";
    }
}