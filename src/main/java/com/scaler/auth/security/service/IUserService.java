package com.scaler.auth.security.service;

import com.scaler.auth.security.dto.ProductPageResponseDTO;
import com.scaler.auth.security.dto.UserProductReqDTO;

public interface IUserService {

    ProductPageResponseDTO findProductsByUser(UserProductReqDTO request);
}
