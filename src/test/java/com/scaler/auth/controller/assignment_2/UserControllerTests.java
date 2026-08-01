package com.scaler.auth.controller.assignment_2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.scaler.auth.assignments_practice.assginment_2.RegistrationController;
import com.scaler.auth.assignments_practice.assignment_2.UserDto;
import com.scaler.auth.security.models.User;
import com.scaler.auth.assignments_practice.services.assignment_2.IRegistrationService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(RegistrationController.class)
public class UserControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IRegistrationService registrationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void whenRegisterNewUserAccount_thenReturnCreatedUser() throws Exception {
        // Given: input DTO
        UserDto dto = new UserDto();
        dto.setEmail("test@example.com");
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setPassword("secret");

        // Expected User returned by service
        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setEmail("test@example.com");
        savedUser.setFirstName("John");
        savedUser.setLastName("Doe");
        savedUser.setPassword("hashedSecret");
        savedUser.setEnabled(true);

        Mockito.when(registrationService.registerNewUserAccount(any(UserDto.class)))
                .thenReturn(savedUser);

        // When: sending POST request
        mockMvc.perform(post("/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                // Then: expect 200 OK and correct JSON fields
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.email", is("test@example.com")))
                .andExpect(jsonPath("$.firstName", is("John")))
                .andExpect(jsonPath("$.lastName", is("Doe")));
    }
}