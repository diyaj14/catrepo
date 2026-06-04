package com.employee.giraffe.model.dto;

import java.math.BigDecimal;

public record orderItemResponse(
    String productName,
    int quantity,
    BigDecimal totalPrice



){}
