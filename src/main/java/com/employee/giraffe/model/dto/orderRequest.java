package com.employee.giraffe.model.dto;

import java.util.List;

public record orderRequest(
        String customerName,
        String email,
        List<orderItemRequest> items
) {}
