package com.elhalami.Spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){
        return "We miss you Shanuka";
    }
    @PostMapping("/hello")
    public String helloPost(@RequestBody String name){
        return "Hello " + name +"!";
    }
}
