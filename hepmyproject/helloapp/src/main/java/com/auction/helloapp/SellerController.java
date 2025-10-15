
package com.auction.helloapp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SellerController {
    private final ProductRepository productRepository;

    @Autowired
    public SellerController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/seller")
    public String showSellerPanel(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "seller";
    }

    @PostMapping("/seller/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam String description,
                             @RequestParam Double startingBid,
                             @RequestParam(required = false) String imageUrl,
                             Model model) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setStartingBid(startingBid);
        product.setImageUrl(imageUrl);
        productRepository.save(product);
        return "redirect:/seller";
    }

    // Seed random products on startup
    @Bean
    public CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Product car = new Product();
                car.setName("Car");
                car.setDescription("A fast sports car");
                car.setStartingBid(10000.0);
                car.setImageUrl("https://images.unsplash.com/photo-1511918984145-48de785d4c4e");
                productRepository.save(car);

                Product bike = new Product();
                bike.setName("Bike");
                bike.setDescription("A stylish mountain bike");
                bike.setStartingBid(500.0);
                bike.setImageUrl("https://images.unsplash.com/photo-1503736334956-4c8f8e92946d");
                productRepository.save(bike);

                Product watch = new Product();
                watch.setName("Watch");
                watch.setDescription("A luxury wrist watch");
                watch.setStartingBid(250.0);
                watch.setImageUrl("https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b");
                productRepository.save(watch);
            }
        };
    }
}
