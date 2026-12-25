# MemoFlow — High-Performance LRU Cache Visualizer

A zero-backend, single-file interactive browser demo simulating a thread-safe **O(1) LRU Cache** built with a `HashMap` + **Doubly Linked List** and synchronized read/write locking.

## Included Files
- `index.html` — Self-contained interactive visualizer (Dark/Light mode, live Doubly Linked List, HashMap pointer table, hit/miss ratio, capacity slider, thread-safety simulation, eviction log, Big-O readouts, and Java code viewer).
- `LRUCache.java` — Clean, thread-safe generic Java implementation.
- `LRUCacheTest.java` — Standalone unit test suite verifying `O(1)` lookup, LRU eviction order, updates, and concurrent access.

## 3-Step GitHub Pages Setup
1. **Upload files:** Open your target GitHub repository, click **Add file → Upload files**, and drag in `index.html`, `README.md`, `LRUCache.java`, and `LRUCacheTest.java`.
2. **Commit changes:** Keep branch set to `main` and click **Commit changes**.
3. **Enable Pages:** Go to **Settings → Pages**, set **Source** to **Deploy from a branch**, select **`main`** and **`/ (root)`**, and click **Save**. Your live demo will be available at `https://<your-username>.github.io/<repo-name>/` within ~60 seconds.
