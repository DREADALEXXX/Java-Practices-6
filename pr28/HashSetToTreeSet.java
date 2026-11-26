// task1_tree_set/HashSetToTreeSet.java
package task1_tree_set;

import java.util.*;

public class HashSetToTreeSet {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("geeks");
        hashSet.add("practice");
        hashSet.add("contribute");
        hashSet.add("ide");

        System.out.println("Original HashSet: " + hashSet);

        // === Преобразование HashSet → TreeSet ===
        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("TreeSet (sorted): " + treeSet);

        // === Или через List ===
        List<String> list = new ArrayList<>(hashSet);
        Collections.sort(list);
        System.out.println("Sorted List:      " + list);
    }
}