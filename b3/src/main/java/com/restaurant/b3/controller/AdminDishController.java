package com.restaurant.b3.controller;

import com.restaurant.b3.common.Dish;
import com.restaurant.b3.service.AdminDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    @Autowired
    private AdminDishService dishService;

    @GetMapping("/dishes")
    public String list(Model model) {
        model.addAttribute("listDish", dishService.getAll());
        return "dish-list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable("id") int id, Model model) {
        Dish dish = dishService.getById(id);
        if (dish == null) {
            model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            model.addAttribute("listDish", dishService.getAll());
            return "dish-list";
        }
        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}