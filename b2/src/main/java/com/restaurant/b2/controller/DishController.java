package com.restaurant.b2.controller;

import com.restaurant.b2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/dishes")
    public String showDishList(Model model) {
        model.addAttribute("listDish", dishService.getDishes());
        return "dish-list";
    }
}