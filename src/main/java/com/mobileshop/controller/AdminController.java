package com.mobileshop.controller;

import com.mobileshop.model.Product;
import com.mobileshop.model.User;
import com.mobileshop.service.ProductService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProductService productService;

    // Admin Session Check karne ke liye helper method
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("newProduct", new Product());
        return "admin-dashboard";
    }

    @PostMapping("/product/add")
    public String addProduct(@ModelAttribute Product product, 
                             @RequestParam("imageFile") MultipartFile file, 
                             HttpSession session) {
        
        if (!isAdmin(session)) return "redirect:/login";

        try {
            if (!file.isEmpty()) {
                // Folder me image save karne ka logic
                Path uploadDirectory = Paths.get("product-images");
                if (!Files.exists(uploadDirectory)) {
                    Files.createDirectories(uploadDirectory);
                }

                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = uploadDirectory.resolve(fileName);
                
                try (InputStream inputStream = file.getInputStream()) {
                    Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                }

                // Database me URL set karna
                product.setImageUrl("/product-images/" + fileName);

            } else if (product.getId() != null) {
                // Update ke waqt purani image barkarar rakhna
                Product existingProduct = productService.getProductById(product.getId());
                product.setImageUrl(existingProduct.getImageUrl());
            }
            
            productService.saveProduct(product);
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/admin/dashboard";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";
        productService.deleteProduct(id);
        return "redirect:/admin/dashboard";
    }
}