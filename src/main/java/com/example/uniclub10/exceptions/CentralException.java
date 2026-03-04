package com.example.uniclub10.exceptions;

import com.example.uniclub10.response.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class CentralException {

    @ExceptionHandler(exception = {RuntimeException.class})
    public ResponseEntity<?> handleException(RuntimeException e) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(500);
        baseResponse.setMessage(e.getMessage());

        return ResponseEntity.ok(baseResponse);
    }

    @ExceptionHandler(exception = {InsertUpdateException.class})
    public ResponseEntity<?> handleInsertUpdateExceptions(InsertUpdateException e) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(400);
        baseResponse.setMessage(e.getMessage());

        return ResponseEntity.ok(baseResponse);
    }

}
