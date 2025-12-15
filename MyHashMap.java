import java.util.Objects;

class MyHashMap<K, V> {
    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) { this.key = key; this.value = value; }
    }

    private Node<K, V>[] table;
    private static final int INITIAL_CAPACITY = 16;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = new Node[INITIAL_CAPACITY];
    }

    private int index(K key) {
        return key == null ? 0 : Math.abs(key.hashCode()) % table.length;
    }

    public void put(K key, V value) {
        int idx = index(key);
        Node<K, V> node = table[idx];
        if (node == null) {
            table[idx] = new Node<>(key, value);
            return;
        }
        Node<K, V> prev = null;
        while (node != null) {
            if (Objects.equals(node.key, key)) {
                node.value = value;
                return;
            }
            prev = node;
            node = node.next;
        }
        prev.next = new Node<>(key, value);
    }

    public V get(K key) {
        int idx = index(key);
        Node<K, V> node = table[idx];
        while (node != null) {
            if (Objects.equals(node.key, key)) return node.value;
            node = node.next;
        }
        return null;
    }

    public void remove(K key) {
        int idx = index(key);
        Node<K, V> node = table[idx];
        Node<K, V> prev = null;
        while (node != null) {
            if (Objects.equals(node.key, key)) {
                if (prev == null) table[idx] = node.next;
                else prev.next = node.next;
                return;
            }
            prev = node;
            node = node.next;
        }
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        System.out.println("two = " + map.get("two")); // 2
        map.remove("two");
        System.out.println("two after removal = " + map.get("two")); // null

        map.put("one", 10);
        System.out.println("one updated = " + map.get("one")); // 10
    }
}
