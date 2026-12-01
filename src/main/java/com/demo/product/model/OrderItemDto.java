package com.demo.product.model;

public record OrderItemDto(Long itemId, String itemName, int quantity, double unitPrice) {}
