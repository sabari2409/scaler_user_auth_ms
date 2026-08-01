package com.scaler.auth.security.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ProductDTO {

    private UUID uuid;
    private String name;
    private String description;
    private Double price;

}
