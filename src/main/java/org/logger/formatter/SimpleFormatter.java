package org.logger.formatter;

import org.logger.model.LogEvent;

import java.time.format.DateTimeFormatter;

public class SimpleFormatter implements LogFormatter {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public String format(LogEvent event) {

        return new StringBuilder()
                .append(formatter.format(event.getTime()))
                .append(" [").append(event.getLevel()).append("]")
                .append(" [").append(event.getLoggerName()).append("]")
                .append(" [").append(event.getFileName()).append("]")
                .append(" ").append(event.getMessage())
                .toString();
    }
}
