package com.employee.giraffe.model.dto;

import java.math.BigDecimal;

public record orderItemRequest (
    int productId,
    int quantity,
    BigDecimal price


    ){}
