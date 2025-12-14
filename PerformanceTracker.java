public class PerformanceTracker {
    public static void track(String operationName, long startTime) {
        long duration = System.nanoTime() - startTime;
        System.out.println("========= Тривалість операції '" + operationName + "': " + duration + " нс =========");
    }
    
    // Метод-дублер для сумісності з різними викликами
    public static void displayOperationTime(long startTime, String operationName) {
        track(operationName, startTime);
    }
}