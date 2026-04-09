package com.restaurant.b5.repository;

import com.restaurant.b5.common.OrderItem;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {
    public List<OrderItem> getMockOrders() {
        List<OrderItem> list = new ArrayList<>();
        list.add(new OrderItem(1, "Sườn Xào Chua Ngọt", 120000, 2, 0));
        list.add(new OrderItem(2, "Canh Chua Cá Lóc", 85000, 1, 0));
        list.add(new OrderItem(3, "Cơm Tấm Đặc Biệt", 55000, 3, 0));
        return list;
    }
}