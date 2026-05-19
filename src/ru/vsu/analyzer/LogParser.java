package ru.vsu.analyzer;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class LogParser {

    private final DateTimeFormatter formatter;

    public LogParser(DateTimeFormatter formatter) {
        this.formatter = formatter;
    }

    public List<LogEntry> parse(String path) throws IOException {
        if (path.endsWith(".zip")) {
            return parseZip(path);
        }
        return parseTextFile(Paths.get(path));
    }

    private List<LogEntry> parseTextFile(Path path) throws IOException {
        List<LogEntry> entries = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                parseLine(line).ifPresent(entries::add);
            }
        }
        return entries;
    }

    private List<LogEntry> parseZip(String path) throws IOException {
        List<LogEntry> entries = new ArrayList<>();
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(path))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (!entry.isDirectory() && entry.getName().toLowerCase().endsWith(".log")) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(zis));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        parseLine(line).ifPresent(entries::add);
                    }
                    return entries;
                }
            }
        }
        return entries;
    }

    private Optional<LogEntry> parseLine(String line) {
        try {
            line = line.trim();
            if (line.isEmpty()) return Optional.empty();

            String[] parts = line.split("\\s+", 4);
            if (parts.length < 4) return Optional.empty();

            LocalDateTime dt = LocalDateTime.parse(parts[0] + " " + parts[1], formatter);
            LogLevel level = LogLevel.valueOf(parts[2].toUpperCase());
            String message = parts[3];

            return Optional.of(new LogEntry(dt, level, message));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}