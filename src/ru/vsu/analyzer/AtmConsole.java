package ru.vsu.analyzer;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

@Component
public class AtmConsole {

    private final LogParser parser;
    private final LogAnalytics analytics;
    private final LogFilter filter;
    private final Scanner scanner;
    private final DateTimeFormatter dtFormatter;

    private List<LogEntry> allLogs;

    public AtmConsole(LogParser parser, LogAnalytics analytics, LogFilter filter,
                      Scanner scanner, DateTimeFormatter dtFormatter) {
        this.parser = parser;
        this.analytics = analytics;
        this.filter = filter;
        this.scanner = scanner;
        this.dtFormatter = dtFormatter;
    }

    public void start() {
        try {
            System.out.print("Введите путь к файлу или ZIP: ");
            String path = scanner.nextLine();
            allLogs = parser.parse(path);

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
                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    System.out.print("От (yyyy-MM-dd HH:mm:ss): ");
                    String fromStr = scanner.nextLine();
                    if (!fromStr.isEmpty()) filter.from = LocalDateTime.parse(fromStr, dtFormatter);
                    System.out.print("До (yyyy-MM-dd HH:mm:ss): ");
                    String toStr = scanner.nextLine();
                    if (!toStr.isEmpty()) filter.to = LocalDateTime.parse(toStr, dtFormatter);
                } else if (choice.equals("2")) {
                    System.out.print("Введите уровни (INFO, ERROR, WARN, DEBUG, TRACE): ");
                    String[] input = scanner.nextLine().split(",");
                    filter.levels.clear();
                    for (String s : input) {
                        try {
                            filter.levels.add(LogLevel.valueOf(s.trim().toUpperCase()));
                        } catch (Exception ignored) {}
                    }
                } else if (choice.equals("3")) {
                    System.out.print("Порядок (ASC/DESC): ");
                    filter.ascending = scanner.nextLine().equalsIgnoreCase("ASC");
                } else if (choice.equals("4")) {
                    List<LogEntry> filtered = filter.apply(allLogs);
                    if (filtered.isEmpty()) System.out.println("Ничего не найдено.");
                    else filtered.forEach(System.out::println);
                } else if (choice.equals("5")) {
                    filter.reset();
                    System.out.println("Фильтры сброшены.");
                } else if (choice.equals("0")) break;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}