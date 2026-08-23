


package com.cache;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LRUCacheTest {

    private Cache<String, Integer> cache;

    @BeforeEach
    public void setUp() {
        cache = new LRUCache<>(2); // Capacity of 2
    }

    @Test
    public void testPutAndGet() {
        cache.put("A", 1);
        cache.put("B", 2);
        assertEquals(1, cache.get("A"));
        assertEquals(2, cache.get("B"));
    }

    @Test
    public void testEvictionPolicy() {
        cache.put("A", 1);
        cache.put("B", 2);
        cache.get("A"); // Access "A", so "B" becomes LRU
        cache.put("C", 3); // Evicts "B"

        assertEquals(1, cache.get("A"));
        assertNull(cache.get("B")); // "B" should be evicted
        assertEquals(3, cache.get("C"));
    }

    @Test
    public void testUpdateExistingKey() {
        cache.put("A", 1);
        cache.put("A", 100);
        assertEquals(100, cache.get("A"));
        assertEquals(1, cache.size());
    }

    @Test
    public void testClear() {
        cache.put("A", 1);
        cache.put("B", 2);
        cache.clear();
        assertEquals(0, cache.size());
        assertNull(cache.get("A"));
    }
}
