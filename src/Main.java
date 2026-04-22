import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter DT_FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern("yyyy-MM-dd HH:mm:ss")
            .optionalStart()
            .appendFraction(java.time.temporal.ChronoField.MILLI_OF_SECOND, 1, 3, true)
            .optionalEnd()
            .toFormatter();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LogParser parser = new LogParser();
        LogAnalytics analytics = new LogAnalytics();
        LogFilter filter = new LogFilter();

        try {
            System.out.print("Введите путь к файлу или ZIP: ");
            String path = sc.nextLine();
            List<LogEntry> allLogs = parser.parse(path);

            if (allLogs.isEmpty()) {
                System.out.println("Логи не найдены.");
                return;
            }

            System.out.println("Загружено логов: " + allLogs.size());
            analytics.createReport(allLogs, "report.txt");
            System.out.println("Отчет report.txt сформирован.");

            while (true) {
                System.out.println("\n--- УПРАВЛЕНИЕ ДАННЫМИ ---");
                System.out.println("1. Фильтр по дате (from - to)");
                System.out.println("2. Фильтр по уровням (через запятую)");
                System.out.println("3. Сортировка (ASC/DESC)");
                System.out.println("4. ПОКАЗАТЬ РЕЗУЛЬТАТ");
                System.out.println("5. Сбросить фильтры");
                System.out.println("0. Выход");
                System.out.print("Выбор: ");
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    System.out.print("От (yyyy-MM-dd HH:mm:ss): ");
                    String fromStr = sc.nextLine();
                    if (!fromStr.isEmpty()) filter.from = LocalDateTime.parse(fromStr, DT_FORMATTER);
                    System.out.print("До (yyyy-MM-dd HH:mm:ss): ");
                    String toStr = sc.nextLine();
                    if (!toStr.isEmpty()) filter.to = LocalDateTime.parse(toStr, DT_FORMATTER);
                } else if (choice.equals("2")) {
                    System.out.print("Введите уровни (INFO, ERROR, WARN, DEBUG): ");
                    String[] input = sc.nextLine().split(",");
                    filter.levels.clear();
                    for (String s : input) {
                        try {
                            filter.levels.add(LogLevel.valueOf(s.trim().toUpperCase()));
                        } catch (Exception ignored) {}
                    }
                } else if (choice.equals("3")) {
                    System.out.print("Порядок (ASC/DESC): ");
                    filter.ascending = sc.nextLine().equalsIgnoreCase("ASC");
                } else if (choice.equals("4")) {
                    List<LogEntry> filtered = filter.apply(allLogs);
                    if (filtered.isEmpty()) System.out.println("Ничего не найдено.");
                    else filtered.forEach(System.out::println);
                } else if (choice.equals("5")) {
                    filter = new LogFilter();
                    System.out.println("Фильтры сброшены.");
                } else if (choice.equals("0")) break;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
