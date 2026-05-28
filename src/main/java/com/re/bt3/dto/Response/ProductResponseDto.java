package com.re.bt3.dto.Response;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
@Builder
public class ProductResponseDto {
    private String id;
    private String name;
    private double price;
}
