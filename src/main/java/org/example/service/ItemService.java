package org.example.service;


import org.example.model.Item;
import org.example.repository.ItemRepository;

import java.util.List;

public class ItemService {

    private static ItemRepository itemRepository = new ItemRepository();

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id);
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public boolean deleteItemById(Long id) {
        return itemRepository.deleteById(id);
    }

}

