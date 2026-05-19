package ru.vsu.analyzer;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class LogAnalytics {

    public void createReport(List<LogEntry> logs, String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("1. Общее количество логов: " + logs.size());

            writer.println("\n2. Количество по уровням:");
            logs.stream()
                    .collect(Collectors.groupingBy(LogEntry::getLevel, Collectors.counting()))
                    .forEach((level, count) -> writer.println("- " + level + ": " + count));

            LogEntry first = logs.stream().min(Comparator.comparing(LogEntry::getTimestamp)).orElse(null);
            LogEntry last = logs.stream().max(Comparator.comparing(LogEntry::getTimestamp)).orElse(null);
            writer.println("\n3. Промежуток:");
            writer.println("   Старт: " + (first != null ? first.getTimestamp() : "N/A"));
            writer.println("   Конец: " + (last != null ? last.getTimestamp() : "N/A"));

            writer.println("\n4. Группировка по дням:");
            logs.stream()
                    .collect(Collectors.groupingBy(l -> l.getTimestamp().toLocalDate(), TreeMap::new, Collectors.counting()))
                    .forEach((date, count) -> writer.println("- " + date + ": " + count));

            writer.println("\n5. Самый ошибочный день:");
            logs.stream()
                    .filter(l -> l.getLevel() == LogLevel.ERROR)
                    .collect(Collectors.groupingBy(l -> l.getTimestamp().toLocalDate(), Collectors.counting()))
                    .entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .ifPresentOrElse(
                            e -> writer.println("- " + e.getKey() + " (ошибок: " + e.getValue() + ")"),
                            () -> writer.println("- Нет данных об ошибках")
                    );

            writer.println("\n6. Топ сообщений:");
            logs.stream()
                    .collect(Collectors.groupingBy(LogEntry::getMessage, Collectors.counting()))
                    .entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .limit(5)
                    .forEach(e -> writer.println("- " + e.getKey() + " — " + e.getValue()));
        }
    }
}