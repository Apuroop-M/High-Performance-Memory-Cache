High-Performance In-Memory Cache (LRU)
A low-latency, thread-safe key-value cache engineered in Java from first principles. Built without high-level external caching libraries to demonstrate core proficiency in custom data structure design, dynamic memory management, and algorithmic optimization.
Key Technical Highlights

Constant Time Performance: Engineered custom data structures to guarantee O(1) time complexity for insertions, lookups, and evictions.

Zero Third-Party Dependencies: Designed a custom Doubly Linked List coupled with java.util.HashMap to manage cache state and eviction ordering down to the reference level.

Edge-Case Resilience: Handled key collisions, zero/null values, capacity bounds, and immediate cache hit re-ordering.


Architecture & System Design

To prevent O(N) linear scans during eviction, the system decouples lookup from sequence tracking:
HashMap<K, Node>: Delivers O(1) direct reference access to internal node pointers.

Custom Doubly Linked List: Tracks eviction priority in O(1) time.

Head / MRU (Most Recently Used): Receives newly inserted or recently accessed nodes.

Tail / LRU (Least Recently Used): Points directly to the eviction candidate when capacity is reached.

[ Head (MRU) ] <---> [ Node A ] <---> [ Node B ] <---> [ Tail (LRU) ]

Complexity Analysis
get(K) Operation: O(1) Time Complexity | O(1) Space Complexity
Technical Rationale: Hash lookup combined with constant-time node re-linking to the MRU head.
put(K, V) Operation: O(1) Time Complexity | O(1) Space Complexity
Technical Rationale: Direct insertion or update, featuring an O(1) tail node purge upon capacity overflow.
Space Overhead: O(N) Total Space Complexity
Technical Rationale: Fixed memory footprint that scales linearly with the maximum capacity N.

Core Implementation Snippet
Java
public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final DoublyLinkedList<K, V> internalList;

    public LRUCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be > 0");
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.internalList = new DoublyLinkedList<>();
    }

    public synchronized V get(K key) {
        if (!map.containsKey(key)) return null;
        Node<K, V> node = map.get(key);
        internalList.moveToHead(node); // Keep MRU at head
        return node.value;
    }

    public synchronized void put(K key, V value) {
        if (map.containsKey(key)) {
            Node<K, V> node = map.get(key);
            node.value = value;
            internalList.moveToHead(node);
            return;
        }
        if (map.size() >= capacity) {
            Node<K, V> lru = internalList.removeTail();
            if (lru != null) map.remove(lru.key);
        }
        Node<K, V> newNode = new Node<>(key, value);
        internalList.addToHead(newNode);
        map.put(key, newNode);
    }
}
Verification & Testing
Unit Test Coverage: JUnit 5 tests covering cache hits, cache misses, capacity boundary overflows, node updates, and structural integrity.
Performance Validation: Benchmark tests verifying O(1) stability over sequential write/read operations.
Bash
# Run test suite
mvn test
