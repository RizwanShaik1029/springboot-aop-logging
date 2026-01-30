package com.srb.aecom.AEcom.model.dto;

import java.math.BigDecimal;
import java.util.List;

public record OrderItemResponse(
String productName,
int quantity,
BigDecimal totalPrice
) {
}
