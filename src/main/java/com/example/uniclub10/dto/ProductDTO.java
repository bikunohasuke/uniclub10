package com.example.uniclub10.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ProductDTO {
    private int id;
    private String name;
    private BigDecimal price;
    private String[] image;
}
