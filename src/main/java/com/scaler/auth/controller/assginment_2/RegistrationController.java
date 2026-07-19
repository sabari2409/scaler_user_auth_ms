package com.scaler.auth.controller.assginment_2;

import com.scaler.auth.dto.assignment_2.UserDto;
import com.scaler.auth.models.assignment_1.User;
import com.scaler.auth.services.assignment_2.IRegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("register")
public class RegistrationController {

    @Autowired
    private IRegistrationService registrationService;

    @PostMapping
    public ResponseEntity<User> register(@RequestBody UserDto userDto) {
        User user = this.registrationService.registerNewUserAccount(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
