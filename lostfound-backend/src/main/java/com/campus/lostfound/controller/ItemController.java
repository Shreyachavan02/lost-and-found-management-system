package com.campus.lostfound.controller;

import com.campus.lostfound.model.Item;
import com.campus.lostfound.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@CrossOrigin
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Item addItem(@RequestBody Item item) {
        return service.saveItem(item);
    }

    @GetMapping("/all")
    public List<Item> getItems() {
        return service.getAllItems();
    }
}