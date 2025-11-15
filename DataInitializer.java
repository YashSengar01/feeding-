package com.example.Compare_deals.config;

import com.example.Compare_deals.model.Category;
import com.example.Compare_deals.model.Product;
import com.example.Compare_deals.repository.CategoryRepository;
import com.example.Compare_deals.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

        private final CategoryRepository categoryRepository;
        private final ProductRepository productRepository;

        @Override
        public void run(String... args) throws Exception {

                // ------------------ CREATE CATEGORIES ------------------
                Category electronics = categoryRepository.findById(1L)
                                .orElseGet(() -> {
                                        Category c = new Category();
                                        c.setName("Electronics");
                                        c.setDescription("Electronic gadgets and devices");
                                        return categoryRepository.save(c);
                                });

                Category fashion = categoryRepository.findById(2L)
                                .orElseGet(() -> {
                                        Category c = new Category();
                                        c.setName("Fashion");
                                        c.setDescription("Clothing, accessories, and footwear");
                                        return categoryRepository.save(c);
                                });

                Category home = categoryRepository.findById(3L)
                                .orElseGet(() -> {
                                        Category c = new Category();
                                        c.setName("Home & Garden");
                                        c.setDescription("Furniture, kitchen, and home decor");
                                        return categoryRepository.save(c);
                                });

                // ------------------ CREATE PRODUCTS ------------------
                if (productRepository.count() == 0) {

                        productRepository.save(new Product(
                                        null,
                                        "Samsung Galaxy S23 5G AI Smartphone (Cream, 8GB, 256GB Storage)",
                                        "Latest Samsung flagship phone",
                                        "https://amzn.in/d/guzs7sN",
                                        "Amazon",
                                        new BigDecimal("59990"), // FIXED
                                        new BigDecimal("89999"),
                                        "/images/products/samsung_s23.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Apple AirPods Pro",
                                        "Noise-cancelling earbuds",
                                        "https://www.flipkart.com/apple-airpods-pro",
                                        "Flipkart",
                                        new BigDecimal("24900"),
                                        new BigDecimal("26900"),
                                        "/images/products/airpods_pro.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        false,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Nike Air Max 270",
                                        "Comfortable running shoes",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("12999"),
                                        new BigDecimal("14999"),
                                        "/images/products/nike_airmax270.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        true,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Levi's 501 Jeans",
                                        "Classic straight-fit jeans",
                                        "https://www.flipkart.com/levis-501-jeans",
                                        "Flipkart",
                                        new BigDecimal("3999"),
                                        new BigDecimal("4999"),
                                        "/images/products/levis_501.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Philips Air Fryer",
                                        "Healthy oil-less fryer",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("9999"),
                                        new BigDecimal("11999"),
                                        "/images/products/philips_airfryer.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "IKEA Dining Chair Set",
                                        "Set of 4 chairs",
                                        "https://www.flipkart.com/ikea-dining-chair",
                                        "Flipkart",
                                        new BigDecimal("7999"),
                                        new BigDecimal("8999"),
                                        "/images/products/ikea_chair.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Sony WH-1000XM5",
                                        "Wireless Noise-Canceling Headphones",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("29999"),
                                        new BigDecimal("34999"),
                                        "/images/products/sony_wh1000xm5.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Adidas Ultraboost 22",
                                        "High-performance running shoes",
                                        "https://www.flipkart.com/adidas-ultraboost-22",
                                        "Flipkart",
                                        new BigDecimal("15999"),
                                        new BigDecimal("17999"),
                                        "/images/products/adidas_ultraboost.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        true,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Samsung 55 inch QLED TV",
                                        "Smart 4K QLED TV",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("79999"),
                                        new BigDecimal("89999"),
                                        "/images/products/samsung_tv.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Apple MacBook Air M2",
                                        "Lightweight laptop with M2 chip",
                                        "https://www.flipkart.com/apple-macbook-air-m2",
                                        "Flipkart",
                                        new BigDecimal("119999"),
                                        new BigDecimal("129999"),
                                        "/images/products/macbook_air_m2.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Fossil Men's Watch",
                                        "Analog wristwatch with leather strap",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("8999"),
                                        new BigDecimal("9999"),
                                        "/images/products/fossil_watch.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Reebok Gym Bag",
                                        "Durable sports bag",
                                        "https://www.flipkart.com/reebok-gym-bag",
                                        "Flipkart",
                                        new BigDecimal("1499"),
                                        new BigDecimal("1999"),
                                        "/images/products/reebok_bag.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Prestige Pressure Cooker",
                                        "Stainless steel pressure cooker",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("1999"),
                                        new BigDecimal("2499"),
                                        "/images/products/prestige_pc.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        false,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Havells Mixer Grinder",
                                        "3-in-1 mixer grinder",
                                        "https://www.flipkart.com/havells-mixer-grinder",
                                        "Flipkart",
                                        new BigDecimal("3499"),
                                        new BigDecimal("3999"),
                                        "/images/products/havells_mixer.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Amazon Echo Dot 5th Gen",
                                        "Smart speaker with Alexa",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("4499"),
                                        new BigDecimal("4999"),
                                        "/images/products/echo_dot.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "HP 15 Laptop",
                                        "15-inch laptop for everyday use",
                                        "https://www.flipkart.com/hp-15-laptop",
                                        "Flipkart",
                                        new BigDecimal("44999"),
                                        new BigDecimal("49999"),
                                        "/images/products/hp15.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "Levi's T-Shirt Pack",
                                        "Pack of 3 cotton T-shirts",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("1499"),
                                        new BigDecimal("1799"),
                                        "/images/products/levis_tshirt.jpg",
                                        fashion,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "KitchenAid Hand Blender",
                                        "Versatile hand blender",
                                        "https://www.flipkart.com/kitchenaid-blender",
                                        "Flipkart",
                                        new BigDecimal("3999"),
                                        new BigDecimal("4499"),
                                        "/images/products/kitchenaid_blender.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        false,
                                        false));

                        productRepository.save(new Product(
                                        null,
                                        "LG Refrigerator 260L",
                                        "Double door fridge",
                                        "https://www.amazon.in/dp/B0XXXXXXX",
                                        "Amazon",
                                        new BigDecimal("29999"),
                                        new BigDecimal("34999"),
                                        "/images/products/lg_fridge.jpg",
                                        home,
                                        LocalDateTime.now(),
                                        true,
                                        true));

                        productRepository.save(new Product(
                                        null,
                                        "Sony PlayStation 5",
                                        "Next-gen gaming console",
                                        "https://www.flipkart.com/sony-ps5",
                                        "Flipkart",
                                        new BigDecimal("49999"),
                                        new BigDecimal("54999"),
                                        "/images/products/ps5.jpg",
                                        electronics,
                                        LocalDateTime.now(),
                                        true,
                                        true));
                }

                System.out.println("✅ Sample products inserted successfully!");
        }
}