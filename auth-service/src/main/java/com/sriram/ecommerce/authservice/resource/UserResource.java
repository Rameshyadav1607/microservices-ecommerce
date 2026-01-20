package com.sriram.ecommerce.authservice.resource;

import com.sriram.ecommerce.authservice.domain.UserDomain;
import com.sriram.ecommerce.authservice.domain.UserRegistrationRequest;
import com.sriram.ecommerce.authservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserResource {
    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public UserDomain register(@RequestBody UserRegistrationRequest registrationRequest) {
        return userService.register(registrationRequest);
    }


}
