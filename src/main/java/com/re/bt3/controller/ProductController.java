package com.re.bt3.controller;


import com.re.bt3.dto.ApiResponse;
import com.re.bt3.dto.Request.ProductRequestDto;
import com.re.bt3.dto.Response.ProductResponseDto;
import com.re.bt3.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProduct() {
        List<ProductResponseDto> allProduct = productService.getAllProduct();
        ApiResponse<List<ProductResponseDto>> apiResponse = ApiResponse.<List<ProductResponseDto>>builder()
                .code(200)
                .data(allProduct)
                .message("get all successful")
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(@PathVariable String id) {
        ProductResponseDto product = productService.getProductById(id);
        ApiResponse<ProductResponseDto> apiResponse = ApiResponse.<ProductResponseDto>builder()
                .code(200)
                .data(product)
                .message("get product successful")
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDto>> createProduct(@RequestBody ProductRequestDto requestDto) {
        ProductResponseDto product = productService.createProduct(requestDto);
        ApiResponse<ProductResponseDto> apiResponse = ApiResponse.<ProductResponseDto>builder()
                .code(201)
                .data(product)
                .message("create product successful")
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> updateProduct(
            @PathVariable String id,
            @RequestBody ProductRequestDto requestDto
    ) {
        ProductResponseDto product = productService.updateProduct(id, requestDto);
        ApiResponse<ProductResponseDto> apiResponse = ApiResponse.<ProductResponseDto>builder()
                .code(200)
                .data(product)
                .message("update product successful")
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .code(200)
                .message("delete product successful")
                .build();
        return ResponseEntity.ok(apiResponse);
    }
}
