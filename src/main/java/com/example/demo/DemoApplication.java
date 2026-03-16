package com.example.demo;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	@Autowired
	private CategoryRepository categoryRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Add sample categories if none exist
		if (categoryRepository.count() == 0) {
			categoryRepository.save(new Category("Electronics"));
			categoryRepository.save(new Category("Clothing"));
			categoryRepository.save(new Category("Books"));
			categoryRepository.save(new Category("Điện thoại"));
			categoryRepository.save(new Category("Laptop"));
			categoryRepository.save(new Category("Đồng hồ"));
			categoryRepository.save(new Category("Phụ kiện"));
		}
	}

}
