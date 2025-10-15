package com.auction.helloapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class HomeController {
    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping({"/home", "/"})
    public String showHomePage(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "home";
    }

    @PostMapping("/role")
    public String selectRole(@RequestParam String role, Model model) {
        switch (role) {
            case "buyer":
                return "redirect:/buyer";
            case "seller":
                return "redirect:/seller";
            default:
                model.addAttribute("error", "Invalid role selected");
                return "home";
        }
    }
}
