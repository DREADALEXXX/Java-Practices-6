// task4_priority/PriorityQueueDemo.java
package task4_priority;

import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        // === TreeSet как «очередь с приоритетом» ===
        NavigableSet<Integer> prioritySet = new TreeSet<>();

        System.out.println("=== Добавление 10 элементов ===");
        int[] items = {5, 2, 8, 1, 9, 3, 7, 4, 6, 10};
        for (int x : items) prioritySet.add(x);
        System.out.println("TreeSet (отсортирован): " + prioritySet);

        System.out.println("\n=== Извлечение нескольких (min) ===");
        for (int i = 0; i < 3; i++) {
            if (!prioritySet.isEmpty()) {
                int min = prioritySet.pollFirst();   // «dequeue» min
                System.out.println("Извлечён: " + min);
            }
        }
        System.out.println("Остаток: " + prioritySet);

        // === Альтернатива: PriorityQueue (настоящая очередь с приоритетом) ===
        System.out.println("\n=== PriorityQueue (min-heap) ===");
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : items) pq.offer(x);

        while (!pq.isEmpty() && pq.size() > 7) {
            System.out.println("poll() → " + pq.poll());
        }
        System.out.println("Остаток: " + pq);
    }
}