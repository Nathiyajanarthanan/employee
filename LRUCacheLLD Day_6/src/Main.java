public class Main {
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);

        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);

        System.out.println("get(1) = " + cache.get(1));
        cache.put(4, 400); // Evicts key 2 because it is least recently used.

        cache.display();
        System.out.println("get(2) = " + cache.get(2));
        System.out.println("get(4) = " + cache.get(4));
    }
}
