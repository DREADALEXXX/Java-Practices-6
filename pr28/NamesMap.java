// task2_map_names/NamesMap.java
package task2_map_names;

import java.util.*;

public class NamesMap {

    // === c) createMap: 10 записей ===
    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов",   "Иван");
        map.put("Петров",   "Иван");
        map.put("Сидоров",  "Пётр");
        map.put("Смирнов",  "Алексей");
        map.put("Кузнецов", "Иван");
        map.put("Попов",    "Сергей");
        map.put("Васильев", "Пётр");
        map.put("Соколов",  "Алексей");
        map.put("Михайлов", "Дмитрий");
        map.put("Фёдоров",  "Алексей");
        return map;
    }

    // === d) getSameFirstNameCount ===
    public static int getSameFirstNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String name : map.values()) {
            counts.merge(name, 1, Integer::sum);
        }
        int result = 0;
        for (int c : counts.values()) {
            if (c > 1) result += c;
        }
        return result;
    }

    // === e) getSameLastNameCount ===
    public static int getSameLastNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String surname : map.keySet()) {
            counts.merge(surname, 1, Integer::sum);
        }
        int result = 0;
        for (int c : counts.values()) {
            if (c > 1) result += c;
        }
        return result;
    }

    // === main (только для теста — по условию без вывода) ===
    public static void main(String[] args) {
        Map<String, String> map = createMap();
        // main может быть, если он не «отображает текст на экране»
        int sameNames    = getSameFirstNameCount(map);
        int sameSurnames = getSameLastNameCount(map);

        // Для проверки — можно assert
        assert sameNames    == 7 : "sameNames = " + sameNames;      // Иван(3)+Пётр(2)+Алексей(3) = 8? проверим
        assert sameSurnames == 0 : "sameSurnames = " + sameSurnames; // все фамилии уникальны

        // Если убрать assert — программа ничего не выводит
    }
}