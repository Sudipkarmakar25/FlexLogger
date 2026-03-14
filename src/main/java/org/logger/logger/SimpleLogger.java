package org.logger.logger;

import org.logger.formatter.LogFormatter;
import org.logger.helper.GetCallerFileName;
import org.logger.level.LoggerLevel;
import org.logger.model.LogEvent;
import org.logger.writer.LogWriter;

import java.time.LocalDateTime;

public class SimpleLogger implements CustomLogger {

    private final LogFormatter logFormatter;
    private final LogWriter logWriter;
    private final String loggerName;

    public SimpleLogger(LogFormatter logFormatter, LogWriter logWriter, String loggerName) {
        this.logFormatter = logFormatter;
        this.logWriter = logWriter;
        this.loggerName = loggerName;
    }

    @Override
    public void log(LoggerLevel level, String message) {

        LogEvent logevent = LogEvent.builder()
                .time(LocalDateTime.now())
                .level(level)
                .message(message)
                .fileName(GetCallerFileName.getCallerFileName())
                .loggerName(loggerName)
                .build();

        String formattedLog = logFormatter.format(logevent);

        logWriter.write(formattedLog);
    }

    @Override
    public void trace(String message) {
        log(LoggerLevel.TRACE, message);
    }

    @Override
    public void debug(String message) {
        log(LoggerLevel.DEBUG, message);
    }

    @Override
    public void info(String message) {
        log(LoggerLevel.INFO, message);
    }

    @Override
    public void warn(String message) {
        log(LoggerLevel.WARN, message);
    }

    @Override
    public void fatal(String message) {
        log(LoggerLevel.FATAL, message);
    }

    @Override
    public void error(String message) {
        log(LoggerLevel.ERROR, message);
    }
}