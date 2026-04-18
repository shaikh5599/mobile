package com.mobileshop.controller;

import com.mobileshop.model.Product;
import com.mobileshop.model.User;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ShopController {

    @Autowired
<<<<<<< HEAD
    private com.mobileshop.service.ProductService productService;

    @Autowired
    private com.mobileshop.service.UserService userService;
=======
    private com.mobileshop.sevice.ProductService productService;

    @Autowired
    private com.mobileshop.sevice.UserService userService;
>>>>>>> bf0e89b2227c27b8e21783ab007599632a4b5135

    // 1. Home Page (Cart aur Session details pass kar rahe hain)
    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        model.addAttribute("products", productService.getAllProducts());
        
        // Login status check karna
        boolean isLoggedIn = session.getAttribute("user") != null;
        model.addAttribute("isLoggedIn", isLoggedIn);
        
        // Cart items count
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        int cartCount = (cart != null) ? cart.size() : 0;
        model.addAttribute("cartCount", cartCount);
        
        return "index";
    }

    // 2. Add to Cart Logic
    @GetMapping("/cart/add/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Product product = productService.getProductById(id);
        if (product != null) {
            List<Product> cart = (List<Product>) session.getAttribute("cart");
            if (cart == null) {
                cart = new ArrayList<>();
            }
            cart.add(product);
            session.setAttribute("cart", cart);
        }
        return "redirect:/"; // Add hone ke baad wapas home pe aayega
    }

    // 3. View Cart Page
    @GetMapping("/cart")
    public String viewCart(Model model, HttpSession session) {
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        model.addAttribute("cartItems", cart != null ? cart : new ArrayList<>());
        
        // Total Calculate
        double total = 0;
        if(cart != null) {
            for(Product p : cart) {
                total += p.getPrice();
            }
        }
        model.addAttribute("totalPrice", total);
        return "cart";
    }

    // 4. Single Product Details (Purana wala hi hai)
    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) return "redirect:/";
        model.addAttribute("product", product);
        return "product-details";
    }

    // 5. Registration Form dikhana
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // 6. Registration Data Save karna
    @PostMapping("/register")
    public String processRegister(@ModelAttribute  User user) {
        user.setRole("USER"); // Default role USER
        userService.saveUser (user);
        return "redirect:/login?registered=true";
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> bf0e89b2227c27b8e21783ab007599632a4b5135
