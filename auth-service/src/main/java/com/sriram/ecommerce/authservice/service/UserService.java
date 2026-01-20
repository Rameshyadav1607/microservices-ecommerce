package com.sriram.ecommerce.authservice.service;

//import com.sriram.ecommerce.authservice.config.UserClient;
import com.sriram.ecommerce.authservice.config.UserClient;
import com.sriram.ecommerce.authservice.domain.UserRegistrationRequest;
import com.sriram.ecommerce.authservice.domain.UserDomain;
import com.sriram.ecommerce.authservice.exception.EmailAlreadyExistsException;
import com.sriram.ecommerce.authservice.exception.UserStatusNotFoundException;
import com.sriram.ecommerce.authservice.model.UserStatus;
import com.sriram.ecommerce.authservice.model.Users;
import com.sriram.ecommerce.authservice.repository.UserStatusRepository;
import com.sriram.ecommerce.authservice.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private UserClient userClient;
    @Autowired
    private UserStatusRepository userStatusRepository;

    public UserDomain register(UserRegistrationRequest registrationRequest) {

        if (usersRepository.existsByEmailId(registrationRequest.getEmailId())) {
            throw new EmailAlreadyExistsException(registrationRequest.getEmailId());
        }
        Users users=new Users();
        users.setEmailId(registrationRequest.getEmailId());
        users.setPhoneNumber(registrationRequest.getPhoneNumber());
        users.setPassword(registrationRequest.getPassword());
        users.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        UserStatus activeStatus = userStatusRepository
                .findByStatusCodeIgnoreCase("ACTIVE")
                .orElseThrow(() -> new UserStatusNotFoundException("ACTIVE"));
        users.setUserStatus(activeStatus);
        Users saved = usersRepository.save(users);
        UserDomain userDomain =new UserDomain();
        userDomain.setUserId(saved.getAuthUserId());
        userDomain.setFirstName(registrationRequest.getFirstName());
        userDomain.setLastName(registrationRequest.getLastName());
        UserDomain respose = userClient.createUser(userDomain);
        return respose;
    }
}
