package com.example.shop_project.dto;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
public class OrderDTO {
    private String customerName;
    private String productName;
    private int quantity;

}
