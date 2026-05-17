package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.Item;
import ra.edu.repository.ItemRepository;
import ra.edu.service.ItemService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    @Override
    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    @Override
    public Item findById(Long id) {
        return itemRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("Item not found")
                );
    }

    @Override
    public Item save(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public Item update(Long id, Item item) {
        Item existingItem = itemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item not found")
                );

        existingItem.setName(item.getName());
        existingItem.setQuantity(item.getQuantity());
        existingItem.setPrice(item.getPrice());

        return itemRepository.save(existingItem);
    }


    @Override
    public void delete(Long id) {
        Item existingItem = itemRepository.findById(id).orElseThrow(() ->
                        new RuntimeException("Item not found")
                );

        itemRepository.delete(existingItem);
    }
}