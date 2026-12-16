import java.util.HashMap;
import java.util.Map;

class LRUCache {
    private static class ListNode {
        int key;
        int val;
        ListNode prev;
        ListNode next;

        ListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final Map<Integer, ListNode> map;
    private final ListNode head;
    private final ListNode tail;
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new ListNode(-1, -1);
        this.tail = new ListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    private void remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addTail(ListNode node) {
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
    }

    private void movetotail(ListNode node) {
        remove(node);
        addTail(node);
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        ListNode node = map.get(key);
        movetotail(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            ListNode node = map.get(key);
            node.val = value;
            movetotail(node);
            return;
        }

        ListNode node = new ListNode(key, value);
        map.put(key, node);
        addTail(node);

        if (map.size() > capacity) {
            ListNode lru = head.next;
            remove(lru);
            map.remove(lru.key);
        }
    }
}