package com.sriram.ecommerce.authservice.config;

import com.sriram.ecommerce.authservice.domain.UserDomain;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "user-service",url = "http://localhost:9092")
public interface UserClient {
    @PostMapping("/api/v1/user")
    UserDomain createUser(@RequestBody  UserDomain userDomain);
}
