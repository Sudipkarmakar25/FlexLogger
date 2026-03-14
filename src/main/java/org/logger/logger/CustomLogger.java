package org.logger.logger;

import org.logger.level.LoggerLevel;

public interface CustomLogger {
    void log(LoggerLevel level,String message);

    void trace(String message);
    void debug(String message);
    void info(String message);
    void warn(String message);
    void fatal(String message);
    void error(String message);

}
