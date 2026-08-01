package com.scaler.auth.security.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProductReqDTO {

    public Long userId;
    public Integer pageNumber;
    public Integer pageSize;
}
