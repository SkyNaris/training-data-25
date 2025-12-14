import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DataFileHandler {

    // Замінено на Stream API згідно з п. 2.2 методички
    public static String[] loadArrayFromFile(String filePath) {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            return fileReader.lines()
                    .map(currentLine -> currentLine.trim().replaceAll("^\\uFEFF", "")) // Видалення BOM символів
                    .filter(currentLine -> !currentLine.isEmpty())
                    .toArray(String[]::new); // Конвертація в масив String
        } catch (IOException ioException) {
            throw new RuntimeException("Помилка читання даних з файлу: " + filePath, ioException);
        }
    }
}