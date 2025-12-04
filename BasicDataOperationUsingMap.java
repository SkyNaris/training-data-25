import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Optional; // <--- Додано необхідний імпорт

/**
 * Клас BasicDataOperationUsingMap реалізує операції з колекціями типу Map.
 */
public class BasicDataOperationUsingMap {
    private final Pet KEY_TO_SEARCH_AND_DELETE = new Pet("Луна", "Полярна сова");
    private final Pet KEY_TO_ADD = new Pet("Кір", "Сова вухата");

    private final String VALUE_TO_SEARCH_AND_DELETE = "Олена";
    private final String VALUE_TO_ADD = "Богдан";

    private Hashtable<Pet, String> hashtable;
    private TreeMap<Pet, String> treeMap;

    static class OwnerValueComparator implements Comparator<Map.Entry<Pet, String>> {
        @Override
        public int compare(Map.Entry<Pet, String> e1, Map.Entry<Pet, String> e2) {
            String v1 = e1.getValue();
            String v2 = e2.getValue();
            if (v1 == null && v2 == null) return 0;
            if (v1 == null) return -1;
            if (v2 == null) return 1;
            return v1.compareTo(v2);
        }
    }

    public static class Pet implements Comparable<Pet> {
        private final String nickname;
        private final String species;

        public Pet(String nickname) {
            this.nickname = nickname;
            this.species = null;
        }

        public Pet(String nickname, String species) {
            this.nickname = nickname;
            this.species = species;
        }

        public String getNickname() { return nickname; }
        public String getSpecies() { return species; }

        @Override
        public int compareTo(Pet other) {
            if (other == null) return 1;
            int nicknameComparison = 0;
            if (this.nickname == null && other.nickname == null) nicknameComparison = 0;
            else if (this.nickname == null) nicknameComparison = -1;
            else if (other.nickname == null) nicknameComparison = 1;
            else nicknameComparison = this.nickname.compareTo(other.nickname);
            
            if (nicknameComparison != 0) return nicknameComparison;
            
            if (this.species == null && other.species == null) return 0;
            if (this.species == null) return 1;
            if (other.species == null) return -1;
            return other.species.compareTo(this.species);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Pet pet = (Pet) obj;
            boolean nicknameEquals = nickname != null ? nickname.equals(pet.nickname) : pet.nickname == null;
            boolean speciesEquals = species != null ? species.equals(pet.species) : pet.species == null;
            return nicknameEquals && speciesEquals;
        }

        @Override
        public int hashCode() {
            int result = nickname != null ? nickname.hashCode() : 0;
            result = 31 * result + (species != null ? species.hashCode() : 0);
            return result;
        }

        @Override
        public String toString() {
            if (species != null) {
                return "Pet{nickname='" + nickname + "', species='" + species + "', hashCode=" + hashCode() + "}";
            }
            return "Pet{nickname='" + nickname + "', hashCode=" + hashCode() + "}";
        }
    }

    BasicDataOperationUsingMap(Hashtable<Pet, String> hashtable, TreeMap<Pet, String> treeMap) {
        this.hashtable = hashtable;
        this.treeMap = treeMap;
    }
    
    public void executeDataOperations() {
        System.out.println("========= Операції з Hashtable =========");
        findByKeyInHashtable();
        findByValueInHashtable();
        
        // Демонстрація нового методу Stream API для Hashtable
        System.out.println("--- Stream API пошук ---");
        findByValueUsingStream(hashtable, VALUE_TO_SEARCH_AND_DELETE);
        System.out.println("------------------------");

        sortHashtable();
        addEntryToHashtable();
        removeByKeyFromHashtable();
        removeByValueFromHashtable();
               
        System.out.println("\n\n========= Операції з TreeMap =========");
        findByKeyInTreeMap();
        findByValueInTreeMap();
        
        // Демонстрація нового методу Stream API для TreeMap
        System.out.println("--- Stream API пошук ---");
        findByValueUsingStream(treeMap, VALUE_TO_SEARCH_AND_DELETE);
        System.out.println("------------------------");

        addEntryToTreeMap();
        removeByKeyFromTreeMap();
        removeByValueFromTreeMap();
    }

    // === НОВИЙ МЕТОД (Stream API) ===
    /**
     * Шукає запис у мапі за значенням (ім'ям власника) використовуючи Stream API.
     * @param map мапа, в якій здійснюється пошук
     * @param valueToFind значення (ім'я власника), яке шукаємо
     */
    public void findByValueUsingStream(Map<Pet, String> map, String valueToFind) {
        long timeStart = System.nanoTime();

        // 1. Створюємо потік (stream) із пар ключ-значення
        Optional<Map.Entry<Pet, String>> foundEntry = map.entrySet().stream()
            // 2. Фільтруємо: залишаємо тільки ті, де значення співпадає з шуканим
            .filter(entry -> valueToFind.equals(entry.getValue()))
            // 3. Беремо перший-ліпший знайдений елемент
            .findFirst();

        PerformanceTracker.displayOperationTime(timeStart, "пошук через Stream API");

        // 4. Обробляємо результат (Optional)
        foundEntry.ifPresentOrElse(
            entry -> System.out.println("Власника '" + valueToFind + "' знайдено (Stream). Pet: " + entry.getKey()),
            () -> System.out.println("Власник '" + valueToFind + "' відсутній у мапі.")
        );
    }
    // =================================

    private void printHashtable() {
        for (Map.Entry<Pet, String> entry : hashtable.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    private void sortHashtable() {
        long timeStart = System.nanoTime();
        List<Pet> sortedKeys = new ArrayList<>(hashtable.keySet());
        Collections.sort(sortedKeys);
        Hashtable<Pet, String> sortedHashtable = new Hashtable<>();
        for (Pet key : sortedKeys) {
            sortedHashtable.put(key, hashtable.get(key));
        }
        hashtable = sortedHashtable;
        PerformanceTracker.displayOperationTime(timeStart, "сортування Hashtable за ключами");
    }

    void findByKeyInHashtable() {
        long timeStart = System.nanoTime();
        boolean found = hashtable.containsKey(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в Hashtable");
        if (found) System.out.println("Елемент знайдено: " + hashtable.get(KEY_TO_SEARCH_AND_DELETE));
    }

    void findByValueInHashtable() {
        long timeStart = System.nanoTime();
        List<Map.Entry<Pet, String>> entries = new ArrayList<>(hashtable.entrySet());
        OwnerValueComparator comparator = new OwnerValueComparator();
        Collections.sort(entries, comparator);
        Map.Entry<Pet, String> searchEntry = new Map.Entry<Pet, String>() {
            public Pet getKey() { return null; }
            public String getValue() { return VALUE_TO_SEARCH_AND_DELETE; }
            public String setValue(String value) { return null; }
        };
        int position = Collections.binarySearch(entries, searchEntry, comparator);
        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в Hashtable");
        if (position >= 0) System.out.println("Власника знайдено (Binary): " + entries.get(position).getKey());
    }

    void addEntryToHashtable() {
        long timeStart = System.nanoTime();
        hashtable.put(KEY_TO_ADD, VALUE_TO_ADD);
        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до Hashtable");
    }

    void removeByKeyFromHashtable() {
        long timeStart = System.nanoTime();
        hashtable.remove(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з Hashtable");
    }

    void removeByValueFromHashtable() {
        long timeStart = System.nanoTime();
        List<Pet> keysToRemove = new ArrayList<>();
        for (Map.Entry<Pet, String> entry : hashtable.entrySet()) {
            if (entry.getValue() != null && entry.getValue().equals(VALUE_TO_SEARCH_AND_DELETE)) {
                keysToRemove.add(entry.getKey());
            }
        }
        for (Pet key : keysToRemove) hashtable.remove(key);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з Hashtable");
    }

    private void printTreeMap() {
        for (Map.Entry<Pet, String> entry : treeMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    void findByKeyInTreeMap() {
        long timeStart = System.nanoTime();
        boolean found = treeMap.containsKey(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в TreeMap");
        if (found) System.out.println("Елемент знайдено: " + treeMap.get(KEY_TO_SEARCH_AND_DELETE));
    }

    void findByValueInTreeMap() {
        long timeStart = System.nanoTime();
        List<Map.Entry<Pet, String>> entries = new ArrayList<>(treeMap.entrySet());
        OwnerValueComparator comparator = new OwnerValueComparator();
        Collections.sort(entries, comparator);
        Map.Entry<Pet, String> searchEntry = new Map.Entry<Pet, String>() {
            public Pet getKey() { return null; }
            public String getValue() { return VALUE_TO_SEARCH_AND_DELETE; }
            public String setValue(String value) { return null; }
        };
        int position = Collections.binarySearch(entries, searchEntry, comparator);
        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в TreeMap");
        if (position >= 0) System.out.println("Власника знайдено (Binary): " + entries.get(position).getKey());
    }

    void addEntryToTreeMap() {
        long timeStart = System.nanoTime();
        treeMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до TreeMap");
    }

    void removeByKeyFromTreeMap() {
        long timeStart = System.nanoTime();
        treeMap.remove(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з TreeMap");
    }

    void removeByValueFromTreeMap() {
        long timeStart = System.nanoTime();
        List<Pet> keysToRemove = new ArrayList<>();
        for (Map.Entry<Pet, String> entry : treeMap.entrySet()) {
            if (entry.getValue() != null && entry.getValue().equals(VALUE_TO_SEARCH_AND_DELETE)) {
                keysToRemove.add(entry.getKey());
            }
        }
        for (Pet key : keysToRemove) treeMap.remove(key);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з TreeMap");
    }

    public static void main(String[] args) {
        Hashtable<Pet, String> hashtable = new Hashtable<>();
        hashtable.put(new Pet("Тум", "Сова вухата"), "Андрій");
        hashtable.put(new Pet("Луна", "Полярна сова"), "Ірина");
        hashtable.put(new Pet("Барсик", "Сова сіра"), "Олена");
        
        TreeMap<Pet, String> treeMap = new TreeMap<Pet, String>() {{
            put(new Pet("Тум", "Сова вухата"), "Андрій");
            put(new Pet("Луна", "Полярна сова"), "Ірина");
            put(new Pet("Барсик", "Сова сіра"), "Олена");
        }};

        BasicDataOperationUsingMap operations = new BasicDataOperationUsingMap(hashtable, treeMap);
        operations.executeDataOperations();
    }
}