package com.telusko.SpringEcom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}

//Client sends OrderRequest
//Controller receives it
//Service converts DTO → Entity (Order)
//Save to DB
//Convert Entity → OrderResponse
//Send response