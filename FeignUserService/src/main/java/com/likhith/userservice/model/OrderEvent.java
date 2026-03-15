package com.likhith.userservice.model;

import lombok.Data;

@Data
public class OrderEvent {
	
	private Long id;

    //private Long userId;

    private String itemName;
    
    private double itemPrice;
}
