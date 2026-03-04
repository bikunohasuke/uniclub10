package com.example.uniclub10.controller;

import com.example.uniclub10.request.GetProductRequest;
import com.example.uniclub10.request.InsertProductRequest;
import com.example.uniclub10.response.BaseResponse;
import com.example.uniclub10.services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductServices productServices;

    @PostMapping
    public ResponseEntity<?> insertProduct(InsertProductRequest request) {
        productServices.insertProduct(request);
        return ResponseEntity.ok("Insert product");
    }

    @GetMapping
    public ResponseEntity<?> getAllProduct(GetProductRequest request) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Successfully retrieved all products");
//        baseResponse.setData(productServices.getAllProduct(request.getPageNumber(), request.getPageSize()));
        baseResponse.setData(productServices.getAllProductNoPaging());

        return ResponseEntity.ok(baseResponse);
    }

    /**
     * Tính năng đăng nhập
     * - Validation
     * - Đăng nhập sai 3 lần tạm khóa 15p
     * - Sau 15p vẫn đăng nhập sai khóa vĩnh viễn
     * - Chặn đăng nhập cùng lúc nhiều Browser ( Đã đăng nhập Browser này thì không được phép đăng nhập Browser khác ). Bắt buộc sử dụng Redis
     * Tính năng đăng ký
     * - Validation
     * - Đăng ký thành công phải gửi mail và bắt buộc sử dụng Kafka để làm trung gian gửi email
     *
     * Hiển thị được sản phẩm
     * Giỏ hàng
     * Thanh toán
     * Tìm kiếm
     *
     * Admin
     * - CRUD các tính năng liên quan đến sản phẩm
     * - Upload file
     *
     */

}
