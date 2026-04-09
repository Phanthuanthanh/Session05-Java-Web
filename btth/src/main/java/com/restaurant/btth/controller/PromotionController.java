package com.restaurant.btth.controller;

import com.restaurant.btth.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PromotionController {

    @GetMapping("/promotions")
    public String showPromotions(ModelMap model) {
        List<Dish> list = new ArrayList<>();
        list.add(new Dish(1, "Pizza Hải Sản", 250000, 25));
        list.add(new Dish(2, "Mỳ Ý Bò Bằm", 120000, 15));
        list.add(new Dish(3, "Gà Rán Giòn", 80000, 30));

        model.addAttribute("dishes", list);
        return "promotion-list";
    }
}