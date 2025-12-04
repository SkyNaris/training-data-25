import java.util.Arrays;
import java.util.TreeSet;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * Клас BasicDataOperationUsingSet реалізує операції з множиною TreeSet для String.
 */
public class BasicDataOperationUsingSet {
    String stringValueToSearch;
    String[] dateTimeArray;
    Set<String> dateTimeSet = new TreeSet<>();

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * * @param stringValueToSearch Значення для пошуку
     * @param dateTimeArray Масив String
     */
    BasicDataOperationUsingSet(String stringValueToSearch, String[] dateTimeArray) {
        this.stringValueToSearch = stringValueToSearch;
        this.dateTimeArray = dateTimeArray;
        this.dateTimeSet = new TreeSet<>(Arrays.asList(dateTimeArray));
    }
    
    /**
     * Запускає комплексний аналіз даних з використанням множини TreeSet.
     */
    public void executeDataAnalysis() {
        // спочатку аналізуємо множину
        findInSet();
        locateMinMaxInSet();
        analyzeArrayAndSet();

        // потім обробляємо масив
        findInArray();
        locateMinMaxInArray();

        performArraySorting();

        findInArray();
        locateMinMaxInArray();

        // зберігаємо відсортований масив до файлу
        DataFileHandler.writeArrayToFile(dateTimeArray, BasicDataOperation.PATH_TO_DATA_FILE + ".sorted");
    }

    /**
     * Упорядковує масив об'єктів String за зростанням за допомогою Stream API.
     */
    private void performArraySorting() {
        long timeStart = System.nanoTime();

        dateTimeArray = Arrays.stream(dateTimeArray)
                              .sorted()
                              .toArray(String[]::new);

        PerformanceTracker.displayOperationTime(timeStart, "упорядкування масиву дати i часу");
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

        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в масивi дати i часу");

        if (position >= 0) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві за допомогою Stream API.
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

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної дати в масивi");

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Здійснює пошук конкретного значення в множині за допомогою Stream API.
     */
    private void findInSet() {
        long timeStart = System.nanoTime();

        boolean elementExists = dateTimeSet.stream()
                .anyMatch(dateTime -> dateTime.equals(stringValueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в TreeSet дати i часу");

        if (elementExists) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в TreeSet");
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в TreeSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині за допомогою Stream API.
     */
    private void locateMinMaxInSet() {
        if (dateTimeSet == null || dateTimeSet.isEmpty()) {
            System.out.println("TreeSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        String minValue = dateTimeSet.stream()
                .min(String::compareTo)
                .orElse(null);
       
        String maxValue = dateTimeSet.stream()
                .max(String::compareTo)
                .orElse(null);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної дати в TreeSet");

        System.out.println("Найменше значення в TreeSet: " + minValue);
        System.out.println("Найбільше значення в TreeSet: " + maxValue);
    }

    /**
     * Аналізує та порівнює елементи масиву та множини за допомогою Stream API.
     */
    private void analyzeArrayAndSet() {
        System.out.println("Кiлькiсть елементiв в масивi: " + dateTimeArray.length);
        System.out.println("Кiлькiсть елементiв в TreeSet: " + dateTimeSet.size());

        boolean allElementsPresent = Arrays.stream(dateTimeArray)
                .allMatch(dateTimeSet::contains);

        if (allElementsPresent) {
            System.out.println("Всi елементи масиву наявні в TreeSet.");
        } else {
            System.out.println("Не всi елементи масиву наявні в TreeSet.");
        }
    }
}