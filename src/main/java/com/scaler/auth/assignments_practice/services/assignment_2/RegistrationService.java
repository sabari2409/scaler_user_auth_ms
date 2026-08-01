//package com.scaler.auth.assignments_practice.services.assignment_2;
//
//import com.scaler.auth.assignments_practice.assignment_2.UserDto;
//import com.scaler.auth.assignments_practice.exceptions.EmailExistsException;
//import com.scaler.auth.security.models.Role;
//import com.scaler.auth.security.models.User;
//import com.scaler.auth.assignments_practice.assignment_2.RoleRepository;
//import com.scaler.auth.assignments_practice.assignment_2.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Collections;
//
//@Service
//public class RegistrationService implements IRegistrationService {
//
//    @Autowired
//    UserRepository userRepository;
//
//    @Autowired
//    RoleRepository roleRepository;
//
//    @Override
//    public User registerNewUserAccount(UserDto accountDto) {
//        String defaultRole = "ROLE_USER";
//        //TODO: Get user by email
//        User user = this.userRepository.findByEmail(accountDto.getEmail());
//        if (user != null)
//            throw new EmailExistsException("There is an account with that email address:" + accountDto.getEmail());
//
//        // TODO: Get role details
//        Role role = this.roleRepository.findByName(defaultRole);
//        if (role == null) throw new RuntimeException("Unable to set default role. Registration denied");
//        User userDetails = new User();
//        userDetails.setEmail(accountDto.getEmail());
//        userDetails.setFirstName(accountDto.getFirstName());
//        userDetails.setLastName(accountDto.getLastName());
//        userDetails.setEnabled(true);
//        userDetails.setTokenExpired(false);
//        userDetails.setPassword(accountDto.getPassword());
//        userDetails.setRoles(Collections.singleton(role));
//        User saveUserDetails = this.userRepository.save(userDetails);
//        return saveUserDetails;
//    }
//}