
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;   // ✅ import this

@RestController
public class HelloController {

    @GetMapping("/HelloWorld")
    public String hello(@RequestParam(required = false, defaultValue = "World") String name) {

        return "Hello "+name;
    }
}
