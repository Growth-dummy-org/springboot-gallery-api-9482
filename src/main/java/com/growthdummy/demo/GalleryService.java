package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GalleryService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Gallery> items = new ArrayList<>();
    private long seq = 0;

    public List<Gallery> findAll() {
        return items;
    }

    public Gallery create(String name) {
        Gallery item = new Gallery(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Gallery item) {
        System.out.println("created gallery " + item.getId());
    }
}
