package com.abc.helloapi.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String getHello(){
       return "Hello World !!";
    }
    
    @PostMapping("/hello")
    public String postHello(@RequestBody String name){
        return "Hello " + name ;
    }
}
