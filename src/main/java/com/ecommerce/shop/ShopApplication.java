package com.ecommerce.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopApplication.class, args);
	}

//	@Bean
//	CommandLineRunner run(ProductRepository repo) {
//		return args -> {
//			repo.save(new Product("Laptop", 50000));
//			repo.save(new Product("Phone", 25000));
//		};
//	}
}

