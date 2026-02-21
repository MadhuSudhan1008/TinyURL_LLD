package Repo;

import Entity.URLMapping;

import java.util.HashMap;

public class URLRepo {

    HashMap<String, URLMapping> storage = new HashMap<>();

    public void save(String shortcode, URLMapping urlMapping) {
        storage.put(shortcode, urlMapping);
    }

    public URLMapping getLongUrl(String shortCode){
        return storage.get(shortCode);
    }

    public boolean existsShortCode(String shortCode){
        return storage.containsKey(shortCode);
    }

}
