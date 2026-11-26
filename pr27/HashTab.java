// task1_hashtab/HashTab.java
package task1_3_hashtab;

import java.util.LinkedList;

public class HashTab<K, V> {

    // === Узел (пара ключ-значение) ===
    private static class Entry<K, V> {
        final K key;
        V value;
        Entry(K key, V value) { this.key = key; this.value = value; }
        @Override public String toString() { return key + "=" + value; }
    }

    // === Внутренняя структура ===
    private LinkedList<Entry<K, V>>[] buckets;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    // === hashtabInit ===
    @SuppressWarnings("unchecked")
    public HashTab() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public HashTab(int capacity) {
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) buckets[i] = new LinkedList<>();
        size = 0;
    }

    // === hashtabHash ===
    private int hashtabHash(K key) {
        if (key == null) return 0;
        int h = key.hashCode();
        h = h ^ (h >>> 16);                       // «перемешивание»
        return Math.floorMod(h, buckets.length);  // 0..length-1
    }

    // === hashtabAdd ===
    public void hashtabAdd(K key, V value) {
        int index = hashtabHash(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];

        for (Entry<K, V> e : bucket) {
            if (e.key.equals(key)) {    // ключ уже есть — замена
                e.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
        size++;
    }

    // === hashtabLookup ===
    public V hashtabLookup(K key) {
        int index = hashtabHash(key);
        for (Entry<K, V> e : buckets[index]) {
            if (e.key.equals(key)) return e.value;
        }
        return null;
    }

    // === hashtabDelete ===
    public V hashtabDelete(K key) {
        int index = hashtabHash(key);
        LinkedList<Entry<K, V>> bucket = buckets[index];

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).key.equals(key)) {
                V value = bucket.remove(i).value;
                size--;
                return value;
            }
        }
        return null;
    }

    public int size()      { return size; }
    public boolean isEmpty() { return size == 0; }

    // === Тест ===
    public static void main(String[] args) {
        HashTab<String, String> tab = new HashTab<>();

        System.out.println("=== Задание 2: 10 элементов ===");
        String[] keys = {"one", "two", "three", "four", "five",
                "six", "seven", "eight", "nine", "ten"};
        for (int i = 0; i < keys.length; i++) {
            tab.hashtabAdd(keys[i], "value" + i);
        }
        System.out.println("Размер: " + tab.size());

        System.out.println("\n=== Задание 3: поиск ===");
        System.out.println("two   → " + tab.hashtabLookup("two"));
        System.out.println("five  → " + tab.hashtabLookup("five"));
        System.out.println("none  → " + tab.hashtabLookup("none"));

        System.out.println("\n=== Задание 3: удаление ===");
        System.out.println("delete 'three' → " + tab.hashtabDelete("three"));
        System.out.println("lookup 'three' → " + tab.hashtabLookup("three"));
        System.out.println("Размер: " + tab.size());

        // Перехеширование (если нужно) — не обязательно
    }
}