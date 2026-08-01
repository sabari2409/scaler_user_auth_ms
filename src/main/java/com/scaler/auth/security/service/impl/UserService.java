package com.scaler.auth.security.service.impl;

import com.scaler.auth.security.config.RestTemplateConfig;
import com.scaler.auth.security.dto.ProductPageResponseDTO;
import com.scaler.auth.security.dto.UserProductReqDTO;
import com.scaler.auth.security.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService implements IUserService {

    @Autowired
    private RestTemplateConfig restTemplateConfig;


    @Override
    public ProductPageResponseDTO findProductsByUser(UserProductReqDTO request) {

        HttpEntity<UserProductReqDTO> httpEntity = new HttpEntity<>(request);

        ResponseEntity<ProductPageResponseDTO> responseEntity =
                this.restTemplateConfig.getRestTemplate().exchange("http://productService/product/user",
                        HttpMethod.POST, httpEntity, ProductPageResponseDTO.class);
        if (!responseEntity.hasBody()) throw new RuntimeException("Product details not found for user");
        return responseEntity.getBody();
    }
}
