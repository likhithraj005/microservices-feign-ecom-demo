package com.likhith.orderservice.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String itemName;
    private double itemPrice;
}
