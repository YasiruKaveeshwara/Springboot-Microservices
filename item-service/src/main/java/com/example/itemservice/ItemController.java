package com.example.itemservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final List<Item> items = new ArrayList<>();
    private int idCounter = 1;

    public ItemController() {
        // Initialize with sample items
        items.add(new Item(idCounter++, "Book"));
        items.add(new Item(idCounter++, "Laptop"));
        items.add(new Item(idCounter++, "Phone"));
    }

    @GetMapping
    public ResponseEntity<List<Item>> getItems() {
        return ResponseEntity.ok(items);
    }

    @PostMapping
    public ResponseEntity<Item> addItem(@RequestBody Item item) {
        item.setId(idCounter++);
        items.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable int id) {
        Optional<Item> item = items.stream()
                .filter(i -> i.getId() == id)
                .findFirst();
        return item.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
