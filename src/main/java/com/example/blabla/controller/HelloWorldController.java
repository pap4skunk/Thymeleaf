package com.example.blabla.controller;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class HelloWorldController {


//http://localhost:8080/hello-world
@GetMapping("/hello-world")
public String helloWorld(Model model){
    model.addAttribute("message", "Hello World!");
    return "hello-world";

    }


}
