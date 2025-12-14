import java.util.Arrays;
import java.util.PriorityQueue; // Варіант: PriorityQueue

public class BasicDataOperationUsingQueue {
    private String valueToSearch;
    private PriorityQueue<String> stringQueue;

    public BasicDataOperationUsingQueue(String valueToSearch, String[] stringArray) {
        this.valueToSearch = valueToSearch;
        // Ініціалізація PriorityQueue
        this.stringQueue = new PriorityQueue<>(Arrays.asList(stringArray));
    }

    public void runDataProcessing() {
        // 1. Пошук елемента (Stream API - п. 2.5.3)
        long start = System.nanoTime();
        boolean elementExists = stringQueue.stream()
                .anyMatch(s -> s.equals(valueToSearch));
        PerformanceTracker.track("пошук елемента в PriorityQueue", start);
        
        if (elementExists) System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");

        // 2. Мін/Макс (Stream API - п. 2.5.3)
        start = System.nanoTime();
        String minValue = stringQueue.stream().min(String::compareTo).orElse(null);
        String maxValue = stringQueue.stream().max(String::compareTo).orElse(null);
        PerformanceTracker.track("визначення мін. і макс. в PriorityQueue", start);
        
        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }
}