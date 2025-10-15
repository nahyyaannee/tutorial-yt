package com.auction.helloapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Random;

@Controller
public class TransactionController {
    private final TransactionRepository transactionRepository;
    private final ProductRepository productRepository;

    @Autowired
    public TransactionController(TransactionRepository transactionRepository, ProductRepository productRepository) {
        this.transactionRepository = transactionRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/transaction")
    public String showTransactionPage(@RequestParam Long productId, Model model) {
        Transaction transaction = transactionRepository.findByProductIdAndCompletedFalse(productId);
        model.addAttribute("transaction", transaction);
        return "transaction";
    }

    @PostMapping("/transaction/confirm")
    public String confirmTransaction(@RequestParam Long transactionId,
                                     @RequestParam String otp,
                                     Model model) {
        Transaction transaction = transactionRepository.findById(transactionId).orElse(null);
        if (transaction == null) {
            model.addAttribute("error", "Transaction not found");
            return "transaction";
        }
        if (!transaction.getOtp().equals(otp)) {
            model.addAttribute("error", "Invalid OTP");
            model.addAttribute("transaction", transaction);
            return "transaction";
        }
        transaction.setCompleted(true);
        transactionRepository.save(transaction);
        model.addAttribute("success", "Transaction completed successfully!");
        model.addAttribute("transaction", transaction);
        return "transaction";
    }

    // Utility to generate OTP (for demonstration)
    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }
}
