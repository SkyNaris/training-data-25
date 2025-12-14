import java.util.*;
import java.util.stream.Collectors;

/**
 * ІНДЗ: Використання Java Record та Comparator.
 * Варіант: Gerbil (піщанка).
 */
public class BasicDataOperationUsingMap {
    
    // ==========================================
    // 1. JAVA RECORD (Замість звичайного класу)
    // ==========================================
    // Record автоматично створює конструктор, equals(), hashCode(), toString() та геттери.
    // Тіло рекорду залишаємо порожнім, як вимагає завдання.
    public record Gerbil(String nickname, int food) {}

    // ==========================================
    // 2. COMPARATOR (Для сортування)
    // ==========================================
    // Оскільки тіло рекорду порожнє і ми не імплементуємо Comparable,
    // створюємо окремий компаратор згідно з варіантом:
    // 1. Кличка (nickname) - за зростанням.
    // 2. Їжа (food) - за зростанням.
    private static final Comparator<Gerbil> GERBIL_COMPARATOR = 
            Comparator.comparing(Gerbil::nickname)
                      .thenComparingInt(Gerbil::food);

    // Константи для тестування
    private final Gerbil KEY_TO_SEARCH = new Gerbil("Бісквіт", 12);
    private final Gerbil KEY_TO_ADD = new Gerbil("Мікс", 20);
    private final String VALUE_TO_SEARCH = "Анна";
    private final String VALUE_TO_ADD = "Тарас";

    private HashMap<Gerbil, String> hashMap;
    private TreeMap<Gerbil, String> treeMap;

    public BasicDataOperationUsingMap() {
        this.hashMap = new HashMap<>();
        // Важливо: TreeMap тепер обов'язково потребує компаратор, 
        // бо наш Record не імплементує Comparable
        this.treeMap = new TreeMap<>(GERBIL_COMPARATOR); 
        
        fillMap(hashMap);
        fillMap(treeMap);
    }

    public void executeDataOperations() {
        System.out.println("========= Операції з HashMap (Record) =========");
        performMapOperations(hashMap, "HashMap");

        System.out.println("\n========= Операції з TreeMap (Record) =========");
        performMapOperations(treeMap, "TreeMap");
    }

    // Універсальний метод для виконання операцій
    private void performMapOperations(Map<Gerbil, String> map, String mapType) {
        // 1. Пошук за ключем
        long start = System.nanoTime();
        boolean foundKey = map.containsKey(KEY_TO_SEARCH);
        PerformanceTracker.track("пошук за ключем в " + mapType, start);
        if (foundKey) System.out.println("Ключ знайдено: " + KEY_TO_SEARCH);

        // 2. Пошук за значенням (Stream API)
        start = System.nanoTime();
        Optional<Map.Entry<Gerbil, String>> foundEntry = map.entrySet().stream()
                .filter(e -> e.getValue().equals(VALUE_TO_SEARCH))
                .findFirst();
        PerformanceTracker.track("пошук за значенням в " + mapType, start);
        foundEntry.ifPresent(e -> System.out.println("Знайдено за значенням: " + e.getKey()));

        // 3. Виведення на екран
        System.out.println("--- Вміст " + mapType + " ---");
        map.forEach((k, v) -> System.out.println("  " + k + " -> " + v));

        // 4. Сортування (тільки для HashMap)
        if (map instanceof HashMap) {
            start = System.nanoTime();
            // Використовуємо наш GERBIL_COMPARATOR для сортування ключів
            Map<Gerbil, String> sorted = map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(GERBIL_COMPARATOR)) 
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

        // 7. Видалення за значенням (Stream API)
        start = System.nanoTime();
        List<Gerbil> keysToRemove = map.entrySet().stream()
                .filter(e -> e.getValue().equals(VALUE_TO_SEARCH))
                .map(Map.Entry::getKey) // Record.nickname() не потрібен тут, беремо весь ключ
                .collect(Collectors.toList());
        keysToRemove.forEach(map::remove);
        PerformanceTracker.track("видалення за значенням з " + mapType, start);
    }
    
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