package com.mobileshop.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mobileshop.model.Product;
import com.mobileshop.sevice.ProductService;


@Controller
public class ShopController {

    @Autowired
    private ProductService productService;

    // Homepage (Sabhi products aur categories dikhane ke liye)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", productService.getAllCategories());
        return "index";
    }

    // Category ke hisaab se filter karne ke liye
    @GetMapping("/category/{catName}")
    public String filterByCategory(@PathVariable String catName, Model model) {
        model.addAttribute("products", productService.getProductsByCategory(catName));
        model.addAttribute("categories", productService.getAllCategories()); // Categories menu ke liye
        model.addAttribute("currentCategory", catName);
        return "index";
    }

 // Single Product ka detail page open karne ke liye
    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/"; // Agar product na mile toh wapas home pe bhej do
        }
        model.addAttribute("product", product);
        return "product-details";
    }
}