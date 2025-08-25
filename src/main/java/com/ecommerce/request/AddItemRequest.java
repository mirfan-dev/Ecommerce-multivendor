package com.ecommerce.request;

import lombok.Data;

@Data
public class AddItemRequest {

    private String sizes;

    private int quantity;

    private Long productId;
}
