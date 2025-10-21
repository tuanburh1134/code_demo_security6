package com.example.securityuidemo.service;

import com.example.securityuidemo.model.Item;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {
  private final Map<Long, Item> store = new LinkedHashMap<>();
  private final AtomicLong seq = new AtomicLong(0);

  public ItemService() {
    save(new Item(null, "Notebook", "Simple lined notebook"));
    save(new Item(null, "Pen", "Blue ink pen"));
  }

  public List<Item> findAll() { return new ArrayList<>(store.values()); }
  public Item findById(Long id) { return store.get(id); }
  public Item save(Item it) {
    if (it.getId() == null) it.setId(seq.incrementAndGet());
    store.put(it.getId(), it);
    return it;
  }
}
