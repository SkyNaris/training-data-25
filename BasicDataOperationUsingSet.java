import java.util.Arrays;
import java.util.TreeSet; // Варіант: TreeSet

public class BasicDataOperationUsingSet {
    private String valueToSearch;
    private String[] originalArray;
    private TreeSet<String> stringSet;

    public BasicDataOperationUsingSet(String valueToSearch, String[] stringArray) {
        this.valueToSearch = valueToSearch;
        this.originalArray = stringArray;
        // Ініціалізація TreeSet (вона автоматично сортує дані)
        this.stringSet = new TreeSet<>(Arrays.asList(stringArray));
    }

    public void executeDataAnalysis() {
        // 1. Пошук елемента (Stream API - п. 2.5.2)
        long start = System.nanoTime();
        boolean elementExists = stringSet.stream()
                .anyMatch(s -> s.equals(valueToSearch));
        PerformanceTracker.track("пошук елемента в TreeSet", start);

        if (elementExists) System.out.println("Елемент знайдено в TreeSet");

        // 2. Порівняння масиву та Set (Stream API - п. 2.5.2)
        start = System.nanoTime();
        boolean allElementsPresent = Arrays.stream(originalArray)
                .allMatch(stringSet::contains);
        PerformanceTracker.track("перевірка наявності всіх елементів масиву в TreeSet", start);

        // 3. Мін/Макс (Stream API - п. 2.5.2)
        start = System.nanoTime();
        String minValue = stringSet.stream().min(String::compareTo).orElse(null);
        String maxValue = stringSet.stream().max(String::compareTo).orElse(null);
        PerformanceTracker.track("визначення мін. і макс. в TreeSet", start);
        
        System.out.println("Найменше значення в Set: " + minValue);
        System.out.println("Найбільше значення в Set: " + maxValue);
    }
}