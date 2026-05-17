package ra.edu.service;

import ra.edu.model.entity.Item;

import java.util.List;

public interface ItemService {
    List<Item> findAll();

    Item findById(Long id);

    Item save(Item item);

    Item update(Long id, Item item);

    void delete(Long id);
}