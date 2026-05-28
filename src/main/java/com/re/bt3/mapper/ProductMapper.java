package com.re.bt3.mapper;

import com.re.bt3.dto.Request.ProductRequestDto;
import com.re.bt3.dto.Response.ProductResponseDto;
import com.re.bt3.entity.Product;

import java.util.List;

public interface ProductMapper {
    Product toEntity(ProductRequestDto requestDto);
    ProductResponseDto toDto(Product product);
    List<ProductResponseDto> listResponseDto(List<Product> productList);
}
