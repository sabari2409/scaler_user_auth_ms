package com.scaler.auth.assignments_practice.services.assignment_2;


import com.scaler.auth.assignments_practice.assignment_2.UserDto;
import com.scaler.auth.security.models.User;

public interface IRegistrationService {
    User registerNewUserAccount(UserDto accountDto);
}
