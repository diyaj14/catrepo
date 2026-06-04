package com.employee.giraffe.model.dto;

import java.time.LocalDate;
import java.util.List;

public record oderResponse(
        String orderId,
        String customerName,
        String email,
        String status,
        LocalDate orderDate,
        List<orderItemResponse> items
) {
}
