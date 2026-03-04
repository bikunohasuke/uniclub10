package com.example.uniclub10.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetProductRequest {
    private int pageNumber;
    private int pageSize;
}
