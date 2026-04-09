package com.restaurant.b5.service;

import com.restaurant.b5.common.OrderItem;
import com.restaurant.b5.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repository;

    public List<OrderItem> getProcessedOrders() {
        return repository.getMockOrders().stream().map(item -> {
            double total = item.getUnitPrice() * item.getQuantity();
            return new OrderItem(item.getId(), item.getName(), item.getUnitPrice(), item.getQuantity(), total);
        }).collect(Collectors.toList());
    }

    public double getGrandTotal(List<OrderItem> items) {
        return items.stream().mapToDouble(OrderItem::getSubTotal).sum();
    }
}