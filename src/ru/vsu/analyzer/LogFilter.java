package ru.vsu.analyzer;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class LogFilter {
    public LocalDateTime from;
    public LocalDateTime to;
    public Set<LogLevel> levels = new HashSet<>();
    public boolean ascending = true;

    public List<LogEntry> apply(List<LogEntry> logs) {
        Stream<LogEntry> stream = logs.stream();

        if (from != null) stream = stream.filter(l -> !l.getTimestamp().isBefore(from));
        if (to != null) stream = stream.filter(l -> !l.getTimestamp().isAfter(to));
        if (!levels.isEmpty()) stream = stream.filter(l -> levels.contains(l.getLevel()));

        Comparator<LogEntry> comparator = Comparator.comparing(LogEntry::getTimestamp);
        if (!ascending) comparator = comparator.reversed();

        return stream.sorted(comparator).collect(Collectors.toList());
    }

    public void reset() {
        this.from = null;
        this.to = null;
        this.levels.clear();
        this.ascending = true;
    }
}