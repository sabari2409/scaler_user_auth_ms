package com.scaler.auth.services.assignment_2;


import com.scaler.auth.dto.assignment_2.UserDto;
import com.scaler.auth.models.assignment_1.User;

public interface IRegistrationService {
    User registerNewUserAccount(UserDto accountDto);
}
