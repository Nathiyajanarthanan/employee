import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Node head = new Node(-1, -1);
    private final Node tail = new Node(-1, -1);

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) {
            return -1;
        }
        moveToMostRecentlyUsed(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node existing = nodes.get(key);

        if (existing != null) {
            existing.value = value;
            moveToMostRecentlyUsed(existing);
            return;
        }

        if (nodes.size() == capacity) {
            Node leastRecentlyUsed = tail.previous;
            unlink(leastRecentlyUsed);
            nodes.remove(leastRecentlyUsed.key);
        }

        Node added = new Node(key, value);
        nodes.put(key, added);
        addAfterHead(added);
    }

    public void display() {
        Node current = head.next;
        System.out.print("Cache (MRU -> LRU): ");
        while (current != tail) {
            System.out.print(current.key + "=" + current.value + " ");
            current = current.next;
        }
        System.out.println();
    }

    private void moveToMostRecentlyUsed(Node node) {
        unlink(node);
        addAfterHead(node);
    }

    private void unlink(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }

    private void addAfterHead(Node node) {
        node.next = head.next;
        node.previous = head;
        head.next.previous = node;
        head.next = node;
    }
}
