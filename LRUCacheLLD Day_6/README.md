# LRU Cache - Java LLD

## Requirements
- Java 17 or later
- No external libraries required

## Run in IntelliJ IDEA Community
1. Extract the ZIP.
2. IntelliJ IDEA -> File -> Open -> select the `LRUCacheLLD` folder.
3. Open `src/Main.java`.
4. Click the green Run icon beside `main()`.

## Design
- `LRUCache`: public cache API (`get`, `put`, `display`)
- `Node`: key/value and previous/next pointers
- HashMap gives O(1) average lookup.
- Doubly linked list gives O(1) node removal and insertion.
- Most recently used node is placed immediately after head.
- Least recently used node is immediately before tail.

## Expected output
```text
get(1) = 100
Cache (MRU -> LRU): 4=400 1=100 3=300
get(2) = -1
get(4) = 400
```
