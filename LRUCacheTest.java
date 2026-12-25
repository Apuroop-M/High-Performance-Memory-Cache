import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Standalone verification test suite for LRUCache.
 * Run with: javac LRUCache.java LRUCacheTest.java && java LRUCacheTest
 */
public class LRUCacheTest {
    public static void main(String[] args) throws InterruptedException {
        testEvictionOrder();
        testUpdatePromotion();
        testConcurrentAccess();
        System.out.println("ALL LRUCache tests passed.");
    }

    private static void testEvictionOrder() {
        LRUCache<String, Integer> cache = new LRUCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        assertEqual(1, cache.get("a"), "get(a) should return 1 and promote a");
        cache.put("c", 3); // should evict "b"
        assertEqual(null, cache.get("b"), "b should have been evicted");
        assertEqual(3, cache.get("c"), "c should be cached");
        assertEqual(1L, cache.getEvictions(), "eviction count should be 1");
    }

    private static void testUpdatePromotion() {
        LRUCache<String, String> cache = new LRUCache<>(2);
        cache.put("k1", "v1");
        cache.put("k2", "v2");
        cache.put("k1", "v1-updated");
        cache.put("k3", "v3"); // evicts k2
        assertEqual("v1-updated", cache.get("k1"), "updated key k1 should stay cached");
        assertEqual(null, cache.get("k2"), "k2 should have been evicted");
    }

    private static void testConcurrentAccess() throws InterruptedException {
        LRUCache<Integer, Integer> cache = new LRUCache<>(50);
        int threads = 8;
        int opsPerThread = 500;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for (int t = 0; t < threads; t++) {
            final int id = t;
            pool.submit(() -> {
                try {
                    for (int i = 0; i < opsPerThread; i++) {
                        int key = (id * 31 + i) % 80;
                        cache.put(key, i);
                        cache.get(key);
                    }
                } finally {
                    latch.countDown();
                }
            });
        }
        latch.await();
        pool.shutdown();
        if (cache.size() > 50) {
            throw new AssertionError("Cache exceeded capacity under concurrency!");
        }
    }

    private static void assertEqual(Object expected, Object actual, String message) {
        if ((expected == null && actual != null) || (expected != null && !expected.equals(actual))) {
            throw new AssertionError(message + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}
