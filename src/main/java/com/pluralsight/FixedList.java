package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {
    private final int maxSize;
    private final List<T> items;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }
    public void add(T item) {
        if (items.size() >= maxSize) {
            System.out.println("Cannot add item: list is full (max size = " + maxSize + ")");
            return;
        }
        items.add(item);
    }
    public List<T> getItems() {
        return items;
    }
}
