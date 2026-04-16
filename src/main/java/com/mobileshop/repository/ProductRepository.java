package com.mobileshop.repository;

import com.mobileshop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Category ke hisaab se products dhundne ke liye
    List<Product> findByCategory(String category);
    
    // Homepage par unique categories dikhane ke liye
    @Query("SELECT DISTINCT p.category FROM Product p")
    List<String> findDistinctCategories();
}