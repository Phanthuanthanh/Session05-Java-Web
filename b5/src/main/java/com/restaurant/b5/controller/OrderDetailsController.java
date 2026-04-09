package com.restaurant.b5.controller;

import com.restaurant.b5.service.OrderService;
import com.restaurant.b5.common.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/bai5")
public class OrderDetailsController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/smart-order")
    public String showSmartOrder(Model model) {
        List<OrderItem> orders = orderService.getProcessedOrders();
        model.addAttribute("items", orders);
        model.addAttribute("totalPrice", orderService.getGrandTotal(orders));
        return "smart-order";
    }
}