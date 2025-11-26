import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Клас BasicDataOperationUsingQueue реалізує роботу з колекціями типу Queue для String.
 */
public class BasicDataOperationUsingQueue {
    private String stringValueToSearch;
    private String[] dateTimeArray; // Ім'я змінної залишено для сумісності, але тип String[]
    private Queue<String> dateTimeQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * * @param stringValueToSearch Значення для пошуку
     * @param dateTimeArray Масив String
     */
    BasicDataOperationUsingQueue(String stringValueToSearch, String[] dateTimeArray) {
        this.stringValueToSearch = stringValueToSearch;
        this.dateTimeArray = dateTimeArray;
        // Використовуємо PriorityQueue для String (сортування за алфавітом)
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
     * Сортує масив об'єктiв String та виводить час.
     */
    private void performArraySorting() {
        long timeStart = System.nanoTime();
        Arrays.sort(dateTimeArray);
        PerformanceTracker.displayOperationTime(timeStart, "упорядкування масиву рядків");
    }

    /**
     * Здійснює пошук конкретного значення в масиві.
     */
    private void findInArray() {
        long timeStart = System.nanoTime();
        
        // binarySearch коректно працює тільки на відсортованому масиві
        int position = Arrays.binarySearch(this.dateTimeArray, stringValueToSearch);
        
        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в масивi рядків");

        if (position >= 0) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві String.
     */
    private void locateMinMaxInArray() {
        if (dateTimeArray == null || dateTimeArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        String minValue = dateTimeArray[0];
        String maxValue = dateTimeArray[0];

        for (String currentElement : dateTimeArray) {
            // ВИПРАВЛЕНО: порівнюємо поточний елемент (currentElement), а не шукане значення
            // Використовуємо compareTo для String: < 0 означає, що currentElement менше minValue
            if (currentElement.compareTo(minValue) < 0) {
                minValue = currentElement;
            }
            // > 0 означає, що currentElement більше maxValue
            if (currentElement.compareTo(maxValue) > 0) {
                maxValue = currentElement;
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального рядка в масивi");

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Здійснює пошук конкретного значення в черзі.
     */
    private void findInQueue() {
        long timeStart = System.nanoTime();

        boolean elementExists = this.dateTimeQueue.contains(stringValueToSearch);

        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в Queue рядків");

        if (elementExists) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі String.
     */
    private void locateMinMaxInQueue() {
        if (dateTimeQueue == null || dateTimeQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        long timeStart = System.nanoTime();

        // Для колекцій використовуємо Collections.min/max
        String minValue = Collections.min(dateTimeQueue);
        String maxValue = Collections.max(dateTimeQueue);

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