package com.restaurant.b2.service;

import com.restaurant.b2.common.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getDishes() {
        List<Dish> list = new ArrayList<>();
        list.add(new Dish(1, "Phở", 65000, true));
        list.add(new Dish(2, "Bún", 50000, false));
        list.add(new Dish(3, "Bánh", 35000, true));
        return list;
    }
}