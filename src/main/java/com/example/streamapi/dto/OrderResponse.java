package com.example.streamapi.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        Long id,
        String status,
        LocalDate orderDate,
        CustomerSummary customer,
        List<ProductSummary> products
) {
    public record CustomerSummary(Long id, String name) {}

    public record ProductSummary(Long id, String name, String category, double price) {}
}
