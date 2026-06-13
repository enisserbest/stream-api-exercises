package com.example.streamapi.mapper;

import com.example.streamapi.dto.CustomerResponse;
import com.example.streamapi.dto.OrderResponse;
import com.example.streamapi.dto.ProductResponse;
import com.example.streamapi.model.Customer;
import com.example.streamapi.model.Order;
import com.example.streamapi.model.Product;

import java.util.List;

public final class EntityMapper {

    private EntityMapper() {}

    public static CustomerResponse toCustomerResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getTier());
    }

    public static ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getCategory(), product.getPrice());
    }

    public static OrderResponse toOrderResponse(Order order) {
        Customer customer = order.getCustomer();
        OrderResponse.CustomerSummary customerSummary =
                new OrderResponse.CustomerSummary(customer.getId(), customer.getName());

        List<OrderResponse.ProductSummary> products = order.getProducts().stream()
                .map(p -> new OrderResponse.ProductSummary(p.getId(), p.getName(), p.getCategory(), p.getPrice()))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getStatus(),
                order.getOrderDate(),
                customerSummary,
                products
        );
    }
}
