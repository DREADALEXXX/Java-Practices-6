// task3_float_hash/FloatHashTable.java
package task3_float_hash;

import java.util.LinkedList;

public class FloatHashTable<V> {

    private static class Entry<V> {
        final double key;
        V value;
        Entry(double key, V value) { this.key = key; this.value = value; }
    }

    private final LinkedList<Entry<V>>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public FloatHashTable(int capacity) {
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) buckets[i] = new LinkedList<>();
        size = 0;
    }

    // === Хеш-функция для double (Sedgewick) ===
    private int hash(double key) {
        long bits = Double.doubleToLongBits(key);
        return Math.floorMod((int)(bits ^ (bits >>> 32)), buckets.length);
    }

    public void put(double key, V value) {
        int index = hash(key);
        for (Entry<V> e : buckets[index]) {
            if (Double.compare(e.key, key) == 0) { e.value = value; return; }
        }
        buckets[index].add(new Entry<>(key, value));
        size++;
    }

    public V get(double key) {
        int index = hash(key);
        for (Entry<V> e : buckets[index]) {
            if (Double.compare(e.key, key) == 0) return e.value;
        }
        return null;
    }

    public V remove(double key) {
        int index = hash(key);
        for (int i = 0; i < buckets[index].size(); i++) {
            if (Double.compare(buckets[index].get(i).key, key) == 0) {
                V value = buckets[index].remove(i).value;
                size--;
                return value;
            }
        }
        return null;
    }

    public int size() { return size; }

    public static void main(String[] args) {
        FloatHashTable<String> tab = new FloatHashTable<>(16);

        tab.put(3.14, "pi");
        tab.put(2.71, "e");
        tab.put(1.41, "sqrt2");
        tab.put(1.73, "sqrt3");
        tab.put(0.0, "zero");

        System.out.println("pi    → " + tab.get(3.14));
        System.out.println("e     → " + tab.get(2.71));
        System.out.println("zero  → " + tab.get(0.0));
        System.out.println("none  → " + tab.get(99.9));

        System.out.println("remove(2.71) → " + tab.remove(2.71));
        System.out.println("get(2.71)    → " + tab.get(2.71));
        System.out.println("size: " + tab.size());
    }
}