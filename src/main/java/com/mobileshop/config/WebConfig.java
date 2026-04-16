package com.mobileshop.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Ye project ke bahar "product-images" naam ka folder banayega aur use read karne dega
        registry.addResourceHandler("/product-images/**")
                .addResourceLocations("file:product-images/");
    }
}