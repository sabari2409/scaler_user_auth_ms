package com.scaler.auth.security.controller;

import com.scaler.auth.security.dto.ProductPageResponseDTO;
import com.scaler.auth.security.dto.UserProductReqDTO;
import com.scaler.auth.security.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private IUserService userService;


    @PostMapping("products")
    public ProductPageResponseDTO findProductsByUser(@RequestBody UserProductReqDTO request) {
        return this.userService.findProductsByUser(request);
    }
}
