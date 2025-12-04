import java.util.Vector;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class BasicDataOperationUsingList {
    private String stringValueToSearch;
    private String[] dateTimeArray;
    private List<String> dateTimeList;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * * @param stringValueToSearch 
     * @param dateTimeArray 
     */
    BasicDataOperationUsingList(String stringValueToSearch, String[] dateTimeArray) {
        this.stringValueToSearch = stringValueToSearch;
        this.dateTimeArray = dateTimeArray;
        this.dateTimeList = new Vector<>(Arrays.asList(dateTimeArray));
    }
    
   
    public void executeDataOperations() {
        findInList();
        locateMinMaxInList();
        
        sortList();
        
        findInList();
        locateMinMaxInList();

        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        
        findInArray();
        locateMinMaxInArray();

    
        DataFileHandler.writeArrayToFile(dateTimeArray, BasicDataOperation.PATH_TO_DATA_FILE + ".sorted");
    }

   
    void performArraySorting() {
        long timeStart = System.nanoTime();

        dateTimeArray = Arrays.stream(dateTimeArray)
                              .sorted()
                              .toArray(String[]::new);

        PerformanceTracker.displayOperationTime(timeStart, "упорядкування масиву дати i часу");
    }

   
    
    void findInArray() {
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

   
    void locateMinMaxInArray() {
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


    void findInList() {
        long timeStart = System.nanoTime();

        int position = IntStream.range(0, dateTimeList.size())
            .filter(i -> stringValueToSearch.equals(dateTimeList.get(i)))
            .findFirst()
            .orElse(-1);

        PerformanceTracker.displayOperationTime(timeStart, "пошук елемента в List дати i часу");        

        if (position >= 0) {
            System.out.println("Елемент '" + stringValueToSearch + "' знайдено в Vector за позицією: " + position);
        } else {
            System.out.println("Елемент '" + stringValueToSearch + "' відсутній в Vector.");
        }
    }

    
    void locateMinMaxInList() {
        if (dateTimeList == null || dateTimeList.isEmpty()) {
            System.out.println("Колекція Vector є пустою або не ініціалізованою.");
            return;
        }

        long timeStart = System.nanoTime();

        String minValue = dateTimeList.stream()
                .min(String::compareTo)
                .orElse(null);
       
        String maxValue = dateTimeList.stream()
                .max(String::compareTo)
                .orElse(null);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної дати в List");

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

   
    void sortList() {
        long timeStart = System.nanoTime();

        dateTimeList = dateTimeList.stream()
                       .sorted()
                       .collect(Collectors.toCollection(Vector::new));

        PerformanceTracker.displayOperationTime(timeStart, "упорядкування Vector дати i часу");
    }
}