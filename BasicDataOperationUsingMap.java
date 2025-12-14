import java.util.*;
import java.util.stream.Collectors;

public class BasicDataOperationUsingMap {
    
    // Внутрішній клас Gerbil (згідно з варіантом)
    static class Gerbil implements Comparable<Gerbil> {
        private final String nickname;
        private final int food;

        public Gerbil(String nickname, int food) {
            this.nickname = nickname;
            this.food = food;
        }

        // Сортування: 1. Кличка, 2. Їжа
        @Override
        public int compareTo(Gerbil other) {
            int res = this.nickname.compareTo(other.nickname);
            if (res != 0) return res;
            return Integer.compare(this.food, other.food);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Gerbil gerbil = (Gerbil) o;
            return food == gerbil.food && Objects.equals(nickname, gerbil.nickname);
        }

        @Override
        public int hashCode() {
            return Objects.hash(nickname, food);
        }

        @Override
        public String toString() {
            return "Gerbil{nickname='" + nickname + "', food=" + food + "}";
        }
    }

    // Константи для тестування
    private final Gerbil KEY_TO_SEARCH = new Gerbil("Бісквіт", 12);
    private final Gerbil KEY_TO_ADD = new Gerbil("Мікс", 20);
    private final String VALUE_TO_SEARCH = "Анна";
    private final String VALUE_TO_ADD = "Тарас";

    private HashMap<Gerbil, String> hashMap;
    private TreeMap<Gerbil, String> treeMap;

    public BasicDataOperationUsingMap() {
        this.hashMap = new HashMap<>();
        this.treeMap = new TreeMap<>();
        fillMap(hashMap);
        fillMap(treeMap);
    }

    public void executeDataOperations() {
        System.out.println("========= Операції з HashMap =========");
        performMapOperations(hashMap, "HashMap");

        System.out.println("\n========= Операції з TreeMap =========");
        performMapOperations(treeMap, "TreeMap");
    }

    // Універсальний метод для виконання операцій (щоб не дублювати код)
    private void performMapOperations(Map<Gerbil, String> map, String mapType) {
        // 1. Пошук за ключем
        long start = System.nanoTime();
        boolean foundKey = map.containsKey(KEY_TO_SEARCH);
        PerformanceTracker.track("пошук за ключем в " + mapType, start);
        if (foundKey) System.out.println("Ключ знайдено: " + KEY_TO_SEARCH);

        // 2. Пошук за значенням (Stream API - п. 3.5)
        start = System.nanoTime();
        Optional<Map.Entry<Gerbil, String>> foundEntry = map.entrySet().stream()
                .filter(e -> e.getValue().equals(VALUE_TO_SEARCH))
                .findFirst();
        PerformanceTracker.track("пошук за значенням в " + mapType, start);
        foundEntry.ifPresent(e -> System.out.println("Знайдено за значенням: " + e.getKey()));

        // 3. Виведення на екран (Stream API - п. 3.3)
        System.out.println("--- Вміст " + mapType + " ---");
        map.forEach((k, v) -> System.out.println("  " + k + " -> " + v));

        // 4. Сортування (тільки для HashMap, бо TreeMap і так сортована)
        if (map instanceof HashMap) {
            start = System.nanoTime();
            // Сортуємо стрімом і збираємо в LinkedHashMap для збереження порядку
            Map<Gerbil, String> sorted = map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                    Map.Entry::getKey, 
                    Map.Entry::getValue, 
                    (e1, e2) -> e1, 
                    LinkedHashMap::new));
            PerformanceTracker.track("сортування " + mapType + " за ключами", start);
            System.out.println("--- Відсортований HashMap ---");
            sorted.forEach((k, v) -> System.out.println("  " + k + " -> " + v));
        }

        // 5. Додавання
        start = System.nanoTime();
        map.put(KEY_TO_ADD, VALUE_TO_ADD);
        PerformanceTracker.track("додавання запису до " + mapType, start);

        // 6. Видалення за ключем
        start = System.nanoTime();
        map.remove(KEY_TO_SEARCH);
        PerformanceTracker.track("видалення за ключем з " + mapType, start);

        // 7. Видалення за значенням (Stream API - п. 3.2)
        start = System.nanoTime();
        List<Gerbil> keysToRemove = map.entrySet().stream()
                .filter(e -> e.getValue().equals(VALUE_TO_SEARCH))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        keysToRemove.forEach(map::remove);
        PerformanceTracker.track("видалення за значенням з " + mapType, start);
    }
    
    // Метод заповнення даними (з вашого варіанту)
    private void fillMap(Map<Gerbil, String> map) {
        map.put(new Gerbil("Apaxic", 15), "Олег");
        map.put(new Gerbil("Бісквіт", 12), "Анна");
        map.put(new Gerbil("Гризлик", 18), "Іван");
        map.put(new Gerbil("Джеррі", 10), "Марія");
        map.put(new Gerbil("Їжак", 14), "Петро");
        map.put(new Gerbil("Бісквіт", 16), "Софія");
        map.put(new Gerbil("Жуйка", 13), "Анна");
        map.put(new Gerbil("Ірис", 11), "Дмитро");
        map.put(new Gerbil("Кекс", 17), "Марія");
        map.put(new Gerbil("Лопушок", 9), "Оксана");
    }

    public static void main(String[] args) {
        new BasicDataOperationUsingMap().executeDataOperations();
    }
}