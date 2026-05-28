package com.re.bt3.mapper.impl;

import com.re.bt3.dto.Request.ProductRequestDto;
import com.re.bt3.dto.Response.ProductResponseDto;
import com.re.bt3.entity.Product;
import com.re.bt3.mapper.ProductMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapperImpl implements ProductMapper {
    @Override
    public Product toEntity(ProductRequestDto requestDto) {
        return Product.builder()
                .name(requestDto.getName())
                .price(requestDto.getPrice())
                .build();
    }

    @Override
    public ProductResponseDto toDto(Product product) {
        return ProductResponseDto.builder()
                .price(product.getPrice())
                .name(product.getName())
                .id(product.getId())
                .build();
    }

    @Override
    public List<ProductResponseDto> listResponseDto(List<Product> productList) {
        return productList.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
