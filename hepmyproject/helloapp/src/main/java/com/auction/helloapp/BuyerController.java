package com.auction.helloapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BuyerController {
    private final ProductRepository productRepository;
    private final BidRepository bidRepository;

    @Autowired
    public BuyerController(ProductRepository productRepository, BidRepository bidRepository) {
        this.productRepository = productRepository;
        this.bidRepository = bidRepository;
    }

    @GetMapping("/buyer")
    public String showBuyerPanel(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "buyer";
    }

    @PostMapping("/buyer/bid")
    public String placeBid(@RequestParam Long productId,
                          @RequestParam Double amount,
                          Model model) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            model.addAttribute("error", "Product not found");
            return "buyer";
        }
        Bid highestBid = bidRepository.findTopByProductIdOrderByAmountDesc(productId);
        if (highestBid != null && amount <= highestBid.getAmount()) {
            model.addAttribute("error", "Bid must be higher than current bid");
            model.addAttribute("products", productRepository.findAll());
            return "buyer";
        }
        Bid bid = new Bid();
        bid.setProduct(product);
        bid.setAmount(amount);
        // TODO: Set user for bid (requires authentication/session)
        bidRepository.save(bid);
        model.addAttribute("success", "Bid placed successfully");
        model.addAttribute("products", productRepository.findAll());
        return "buyer";
    }
}
