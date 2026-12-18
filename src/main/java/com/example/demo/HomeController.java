package com.example.demo;

import com.example.demo.model.Item;
import com.example.demo.repository.ItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class HomeController {

    private final ItemRepository itemRepository;

    public HomeController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("title", "Spring Boot Entry-Level Demo");
        model.addAttribute("items", itemRepository.findAll());
        model.addAttribute("totalCount", itemRepository.count());
        model.addAttribute("timestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return "home";
    }

    @PostMapping("/home/add")
    public String addItem(@RequestParam String name, @RequestParam String description) {
        if (name != null && !name.trim().isEmpty()) {
            itemRepository.save(new Item(name.trim(), description.trim()));
        }
        return "redirect:/home";
    }
}