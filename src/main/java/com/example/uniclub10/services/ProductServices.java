package com.example.uniclub10.services;

import com.example.uniclub10.dto.ProductDTO;
import com.example.uniclub10.request.InsertProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductServices {
    void insertProduct(InsertProductRequest request);
    Page<ProductDTO> getAllProduct(int pageNumber, int pageSize);
    List<ProductDTO> getAllProductNoPaging();
}
