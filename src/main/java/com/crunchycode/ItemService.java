package com.crunchycode;

import java.util.ArrayList;
import java.util.List;

public class ItemService {
    private final List<Item> items = new ArrayList<>();

    public void add(Item item) {
        items.add(item);
    }

    public List<Item> getAll() {
        return new ArrayList<>(items);
    }

    public List<Item> search(String query) {
        List<Item> matches = new ArrayList<>();
        for (Item item : items) {
            if (item.getName().toLowerCase().contains(query.toLowerCase())) {
                matches.add(item);
            }
        }
        return matches;
    }

    public boolean delete(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }
        items.remove(index);
        return true;
    }

    public int count() {
        return items.size();
    }

    public double total() {
        double sum = 0;
        for (Item item : items) {
            sum += item.getValue();
        }
        return sum;
    }

    public double average() {
        return items.isEmpty() ? 0 : total() / items.size();
    }

    public Item highest() {
        Item best = null;
        for (Item item : items) {
            if (best == null || item.getValue() > best.getValue()) best = item;
        }
        return best;
    }

    public Item lowest() {
        Item best = null;
        for (Item item : items) {
            if (best == null || item.getValue() < best.getValue()) best = item;
        }
        return best;
    }
}
