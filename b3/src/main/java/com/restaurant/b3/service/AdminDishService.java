package com.restaurant.b3.service;

import com.restaurant.b3.common.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {
    private List<Dish> menu = new ArrayList<>();

    public AdminDishService() {
        menu.add(new Dish(1, "Phở Thìn", 65000, true));
        menu.add(new Dish(2, "Bún Chả", 50000, false));
        menu.add(new Dish(3, "Bánh Mì", 35000, true));
    }

    public List<Dish> getAll() {
        return menu;
    }

    public Dish getById(int id) {
        return menu.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}