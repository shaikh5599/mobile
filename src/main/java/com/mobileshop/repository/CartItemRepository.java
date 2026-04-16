package com.mobileshop.repository;


import com.mobileshop.model.CartItem;
import com.mobileshop.model.Product;
import com.mobileshop.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    // Fetch all items currently in a specific user's cart
    List<CartItem> findByUser(User user);
    
    // Check if a specific product is already in the user's cart (to increment quantity instead of adding a new row)
    CartItem findByUserAndProduct(User user, Product product);
    
    // Clear the cart after a successful checkout
    void deleteByUser(User user);
}