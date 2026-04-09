package com.restaurant.b4.controller;

import com.restaurant.b4.common.Dish;
import com.restaurant.b4.service.AdminDishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai4")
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
        if (dish == null) return "redirect:/bai4/dishes";
        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}