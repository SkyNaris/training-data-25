import java.util.Arrays;
import java.util.Vector; // Варіант: Vector
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BasicDataOperationUsingList {
    private String valueToSearch;
    private String[] stringArray;
    private Vector<String> stringList;

    public BasicDataOperationUsingList(String valueToSearch, String[] stringArray) {
        this.valueToSearch = valueToSearch;
        this.stringArray = stringArray;
        // Ініціалізація Vector
        this.stringList = new Vector<>(Arrays.asList(stringArray));
    }

    public void executeDataOperations() {
        // --- Робота з МАСИВОМ ---
        
        // 1. Сортування масиву (Stream API - п. 2.4.1)
        long start = System.nanoTime();
        stringArray = Arrays.stream(stringArray)
                .sorted()
                .toArray(String[]::new);
        PerformanceTracker.track("упорядкування масиву рядків", start);

        // 2. Пошук в масиві (Stream API - п. 2.4.2)
        start = System.nanoTime();
        int positionArray = IntStream.range(0, stringArray.length)
                .filter(i -> valueToSearch.equals(stringArray[i]))
                .findFirst()
                .orElse(-1);
        PerformanceTracker.track("пошук елемента в масиві рядків", start);
        if (positionArray != -1) System.out.println("Елемент знайдено в масиві за позицією: " + positionArray);

        // 3. Мін/Макс в масиві (Stream API - п. 2.4.3)
        start = System.nanoTime();
        String minArr = Arrays.stream(stringArray).min(String::compareTo).orElse(null);
        String maxArr = Arrays.stream(stringArray).max(String::compareTo).orElse(null);
        PerformanceTracker.track("визначення мін. і макс. в масиві", start);
        System.out.println("Найменше значення в масиві: " + minArr);
        System.out.println("Найбільше значення в масиві: " + maxArr);


        // --- Робота з КОЛЕКЦІЄЮ (Vector) ---

        // 4. Сортування Vector (Stream API - п. 2.5.1, специфічно для Vector)
        start = System.nanoTime();
        stringList = stringList.stream()
                .sorted()
                .collect(Collectors.toCollection(Vector::new));
        PerformanceTracker.track("упорядкування Vector", start);

        // 5. Пошук в Vector (Stream API - п. 2.5.1)
        start = System.nanoTime();
        int positionList = IntStream.range(0, stringList.size())
                .filter(i -> valueToSearch.equals(stringList.get(i)))
                .findFirst()
                .orElse(-1);
        PerformanceTracker.track("пошук елемента в Vector", start);
        if (positionList != -1) System.out.println("Елемент знайдено в Vector за позицією: " + positionList);

        // 6. Мін/Макс в Vector
        String minList = stringList.stream().min(String::compareTo).orElse(null);
        String maxList = stringList.stream().max(String::compareTo).orElse(null);
        System.out.println("Найменше значення в List: " + minList);
        System.out.println("Найбільше значення в List: " + maxList);
    }
}