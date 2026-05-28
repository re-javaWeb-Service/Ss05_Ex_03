package com.re.bt3.service;

import com.re.bt3.dto.Request.ProductRequestDto;
import com.re.bt3.dto.Response.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto requestDto);
    List<ProductResponseDto> getAllProduct();
    ProductResponseDto getProductById(String id);
    ProductResponseDto updateProduct(String id, ProductRequestDto requestDto);
    void deleteProduct(String id);
}
