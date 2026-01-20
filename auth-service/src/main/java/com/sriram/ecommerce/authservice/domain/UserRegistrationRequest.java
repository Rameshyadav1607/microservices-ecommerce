package com.sriram.ecommerce.authservice.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class UserRegistrationRequest {

    private String firstName;
    private String lastName;
    private String emailId;
    private String password;
    private String phoneNumber;


}
