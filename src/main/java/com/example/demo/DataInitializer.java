package com.example.demo;

import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ItemRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Item("Laptop", "High-performance developer machine"));
                repository.save(new Item("Mechanical Keyboard", "Tactile mechanical switches"));
                repository.save(new Item("Monitor 4K", "Crisp 27-inch developer display"));
            }
        };
    }
}