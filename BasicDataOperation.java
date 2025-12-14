public class BasicDataOperation {
    // Шлях до файлу (має бути в одній папці)
    public static final String PATH_TO_DATA_FILE = "String.data"; 

    String stringValueToSearch;
    String[] stringArray;

    public static void main(String[] args) {
        // Якщо аргумент не передано, беремо значення за замовчуванням
        String searchValue = (args.length > 0) ? args[0] : "Mountains mirrored in deep lakes";
        
        BasicDataOperation app = new BasicDataOperation();
        app.run(searchValue);
    }

    public void run(String searchValue) {
        System.out.println("🚀 РОЗПОЧАТО АНАЛІЗ ДАНИХ String 🚀");
        System.out.println("Пошуковий параметр: " + searchValue);

        this.stringValueToSearch = searchValue;

        // 1. Читання з файлу
        try {
            this.stringArray = DataFileHandler.loadArrayFromFile(PATH_TO_DATA_FILE);
            System.out.println("Файл зчитано. Кількість рядків: " + stringArray.length);
        } catch (Exception e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            // Демонстраційний масив на випадок помилки
            this.stringArray = new String[] {
                "The sun sets behind the hills", "Mountains mirrored in deep lakes", "Test String"
            };
        }

        System.out.println("============================================================");

        // 2. List (Vector)
        new BasicDataOperationUsingList(stringValueToSearch, stringArray).executeDataOperations();
        System.out.println("--------------------------------------------------");

        // 3. Queue (PriorityQueue)
        new BasicDataOperationUsingQueue(stringValueToSearch, stringArray).runDataProcessing();
        System.out.println("--------------------------------------------------");

        // 4. Set (TreeSet)
        new BasicDataOperationUsingSet(stringValueToSearch, stringArray).executeDataAnalysis();
        
        System.out.println("============================================================");
        System.out.println("✅ АНАЛІЗ ЗАВЕРШЕНО ✅");
    }
}