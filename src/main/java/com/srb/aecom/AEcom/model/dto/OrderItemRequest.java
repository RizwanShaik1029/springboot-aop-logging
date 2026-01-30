package com.srb.aecom.AEcom.model.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
        int productId,
        int quantity,
        BigDecimal price
) {
}
