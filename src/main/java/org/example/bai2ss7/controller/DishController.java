package org.example.bai2ss7.controller;

import org.example.bai2ss7.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of(
                "M\u00F3n ch\u00EDnh",
                "\u0110\u1ED3 u\u1ED1ng",
                "Tr\u00E1ng mi\u1EC7ng",
                "Topping"
        );
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Tr\u00E0 s\u1EEFa", "\u0110\u1ED3 u\u1ED1ng"));
        return "dish-edit";
    }

    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}
