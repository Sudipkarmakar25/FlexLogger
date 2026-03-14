package org.logger.factory;

import org.logger.formatter.LogFormatter;
import org.logger.formatter.SimpleFormatter;
import org.logger.logger.CustomLogger;
import org.logger.logger.SimpleLogger;
import org.logger.writer.ConsoleWriter;
import org.logger.writer.LogWriter;

import java.util.concurrent.ConcurrentHashMap;

public class LoggerFactory {
    private static final ConcurrentHashMap<String,CustomLogger>loggers=new ConcurrentHashMap<>();
    private static final String DEFAULT="Default Logger";

    private LoggerFactory(){};
    public static CustomLogger getLogger(String name)
    {
        return loggers.computeIfAbsent(name, k -> createLogger(name));
    }
    public static CustomLogger getLogger()
    {
         return getLogger(DEFAULT);
    }

    private static CustomLogger createLogger(String name)
    {
        LogFormatter logFormatter = new SimpleFormatter();
        LogWriter logWriter = new ConsoleWriter();
        return new SimpleLogger(logFormatter, logWriter,name);
    }


}
