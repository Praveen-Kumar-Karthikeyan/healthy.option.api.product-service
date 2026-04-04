package com.healthy.option.api.product_service.controlleradvice;

import com.healthy.option.api.product_service.dto.ErrorResponse;
import com.healthy.option.api.product_service.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ProductControllerAdvice {

    @ExceptionHandler(ProductNotFoundException.class)
    public ErrorResponse handleProductNotFoundException(ProductNotFoundException exception) {
        return ErrorResponse.builder()
                .createdDate(LocalDateTime.now())
                .errorMessage(exception.getMessage())
                .errorCode(HttpStatus.BAD_REQUEST)
                .build();
    }

}
