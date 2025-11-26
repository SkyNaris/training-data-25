import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataFileHandler {

    public static String[] loadArrayFromFile(String filePath) {
        List<String> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                // ВАЖЛИВО: Жодних перевірок if (!currentLine.isEmpty()), просто читаємо
                if (currentLine.trim().length() > 0) {
                     list.add(currentLine);
                }
            }
        } catch (IOException e) {
            System.out.println("Критична помилка: Не вдалося знайти файл за шляхом: " + filePath);
            System.out.println("Переконайтеся, що папка 'list' існує і файл 'String.data' в ній.");
        }
        return list.toArray(new String[0]);
    }

    public static void writeArrayToFile(String[] dataArray, String filePath) {
        if (dataArray == null || dataArray.length == 0) return;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String value : dataArray) {
                if (value != null) {
                    writer.write(value);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }
}