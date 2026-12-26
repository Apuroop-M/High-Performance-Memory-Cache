# MemoFlow — High-Performance LRU Cache Visualizer

**[Live Demo — Launch Interactive App](https://apuroop-m.github.io/High-Performance-Memory-Cache/)** | [Source Code](https://github.com/Apuroop-M/High-Performance-Memory-Cache)

Prevents slow repeated lookups and unbounded memory growth by simulating a thread-safe `O(1)` LRU cache with live eviction tracing, hit/miss metrics, and synchronized read/write locking.
Built with **Java** (generic thread-safe LRU implementation + unit tests), **HTML/CSS/JavaScript** (interactive visualizer), and **Maven / GitHub Pages**.

### Source Structure (1-Click Jump)
- [`index.html`](./index.html) — Self-contained interactive visualizer (Doubly Linked List, HashMap pointer table, capacity slider, eviction log, thread-safety toggle)
- [`LRUCache.java`](./LRUCache.java) — Generic, thread-safe `O(1)` LRU cache (HashMap + Doubly Linked List)
- [`LRUCacheTest.java`](./LRUCacheTest.java) — Unit tests verifying `O(1)` lookup, LRU eviction order, updates, and concurrent access
- [`pom.xml`](./pom.xml) — Maven build configuration
- [`src/`](./src/) — Source directory

### Run Locally
Open [`index.html`](./index.html) directly in any browser—no build step, install, or backend required.
