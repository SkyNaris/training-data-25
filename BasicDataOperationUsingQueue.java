import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.stream.IntStream;

/**
 * Клас BasicDataOperationUsingQueue реалізує роботу з колекціями типу Queue для String.
 */
public class BasicDataOperationUsingQueue {
    private String stringValueToSearch;
    private String[] dateTimeArray; // Ім'я змінної залишено для сумісності
    private Queue<String> dateTimeQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * * @param stringValueToSearch Значення для пошуку
     * @param dateTimeArray Масив String
     */
    BasicDataOperationUsingQueue(String stringValueToSearch, String[] dateTimeArray) {
        this.stringValueToSearch = stringValueToSearch;
        this.dateTimeArray = dateTimeArray;
        // Використовуємо PriorityQueue для String
        this.dateTimeQueue = new PriorityQueue<>(Arrays.asList(dateTimeArray));
    }
    
    /**
     * Запускає комплексну обробку даних з використанням черги.
     */
    public void runDataProcessing() {
        // спочатку обробляємо чергу
        findInQueue();
        locateMinMaxInQueue();
        performQueueOperations();

        // потім працюємо з масивом
        findInArray();
        locateMinMaxInArray();

        performArraySorting();

        findInArray();
        locateMinMaxInArray();

        // зберігаємо відсортований масив до файлу
        DataFileHandler.writeArrayToFile(dateTimeArray, BasicDataOperation.PATH_TO_DATA_FILE + ".sorted");
    }

    /**
     * Сортує масив об'єктiв String за допомогою Stream API.
     */
    private void performArraySorting() {
        long timeStart = System.nanoTime();
        
        dateTimeArray = Arrays.stream(dateTimeArray)
                              .sorted()
                              .toArray(String[]::new);
                              
        PerformanceTracker.displayOperationTime(timeStart, "упорядкування масиву рядків");
    }

    /**
     * Здійснює пошук конкретного значення в масиві за допомогою Stream API.
     */
    private void findInArray() {
        long timeStart = System.nanoTime();
        
        int position = IntStream.range(0, dateTimeArray.length)
                .filter(i -> stringValueToSearch.equals(dateTimeArray[i]))
                .findFirst()
                .orElse(-1);
        
        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в масивi рядків");

        if (position >= 0) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві String за допомогою Stream API.
     */
    private void locateMinMaxInArray() {
        if (dateTimeArray == null || dateTimeArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        String minValue = Arrays.stream(dateTimeArray)
                                .min(String::compareTo)
                                .orElse(null);

        String maxValue = Arrays.stream(dateTimeArray)
                                .max(String::compareTo)
                                .orElse(null);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального рядка в масивi");

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Здійснює пошук конкретного значення в черзі за допомогою Stream API.
     */
    private void findInQueue() {
        long timeStart = System.nanoTime();

        boolean elementExists = dateTimeQueue.stream()
            .anyMatch(element -> element.equals(stringValueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в Queue рядків");

        if (elementExists) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі String за допомогою Stream API.
     */
    private void locateMinMaxInQueue() {
        if (dateTimeQueue == null || dateTimeQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        long timeStart = System.nanoTime();

        String minValue = dateTimeQueue.stream()
                .min(String::compareTo)
                .orElse(null);
        
        String maxValue = dateTimeQueue.stream()
                .max(String::compareTo)
                .orElse(null);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального рядка в Queue");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою.
     */
    private void performQueueOperations() {
        if (dateTimeQueue == null || dateTimeQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // PriorityQueue в Java впорядковує елементи, тому peek поверне найменший елемент (за алфавітом)
        String headElement = dateTimeQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        headElement = dateTimeQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = dateTimeQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}