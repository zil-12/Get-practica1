package com.example.Practica1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldRestController {
    @GetMapping("/hello")
    public String hellowolrd(){

        return "Hello,World";
    }
    @GetMapping("/saludo/{name}")
    public String mostrar(@PathVariable String name){
        return "hola " +name;
    }
}
