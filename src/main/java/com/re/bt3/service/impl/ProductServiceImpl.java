package com.re.bt3.service.impl;

import com.re.bt3.dto.Request.ProductRequestDto;
import com.re.bt3.dto.Response.ProductResponseDto;
import com.re.bt3.entity.Product;
import com.re.bt3.mapper.ProductMapper;
import com.re.bt3.respository.ProductRepository;
import com.re.bt3.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        Product product = productMapper.toEntity(requestDto);
        Product saveProduct = productRepository.save(product);
        return productMapper.toDto(saveProduct);
    }

    @Override
    public List<ProductResponseDto> getAllProduct() {
        return productMapper.listResponseDto(productRepository.findAll());
    }

    @Override
    public ProductResponseDto getProductById(String id) {
        Product product = findProductById(id);
        return productMapper.toDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(String id, ProductRequestDto requestDto) {
        Product product = findProductById(id);

        product.setName(requestDto.getName());
        product.setPrice(requestDto.getPrice());

        Product saveProduct = productRepository.save(product);

        return productMapper.toDto(saveProduct);
    }

    @Override
    public void deleteProduct(String id) {
        Product product = findProductById(id);
        productRepository.delete(product);
    }

    private Product findProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay san pham voi id: " + id));
    }
}
