package com.sriram.ecommerce.authservice.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class welcomeresource {
    @GetMapping
    public String welcome(){
        return "welcome to spring boot";
    }
}
