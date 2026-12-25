import java.util.HashMap;
import java.util.Map;

/**
 * Thread-safe O(1) LRU Cache using a HashMap and sentinel-bounded Doubly Linked List.
 * Supports synchronized concurrent read/write operations and hit/miss telemetry.
 */
public class LRUCache<K, V> {
    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final Node<K, V> head; // Most Recently Used (MRU) sentinel
    private final Node<K, V> tail; // Least Recently Used (LRU) sentinel

    private long hits = 0;
    private long misses = 0;
    private long evictions = 0;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Cache capacity must be greater than zero.");
        }
        this.capacity = capacity;
        this.map = new HashMap<>(capacity);
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    /** Retrieves value in O(1) time and promotes node to MRU position. */
    public synchronized V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) {
            misses++;
            return null;
        }
        hits++;
        removeNode(node);
        insertFront(node);
        return node.value;
    }

    /** Inserts or updates key-value pair in O(1) time; evicts LRU entry when full. */
    public synchronized void put(K key, V value) {
        Node<K, V> existing = map.get(key);
        if (existing != null) {
            existing.value = value;
            removeNode(existing);
            insertFront(existing);
            return;
        }
        if (map.size() >= capacity) {
            Node<K, V> lru = tail.prev;
            if (lru != head) {
                removeNode(lru);
                map.remove(lru.key);
                evictions++;
            }
        }
        Node<K, V> fresh = new Node<>(key, value);
        insertFront(fresh);
        map.put(key, fresh);
    }

    /** Removes key in O(1) time if present. */
    public synchronized boolean remove(K key) {
        Node<K, V> node = map.remove(key);
        if (node == null) return false;
        removeNode(node);
        return true;
    }

    public synchronized int size() {
        return map.size();
    }

    public synchronized double getHitRate() {
        long total = hits + misses;
        return total == 0 ? 0.0 : (double) hits / total;
    }

    public synchronized long getEvictions() {
        return evictions;
    }

    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertFront(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
