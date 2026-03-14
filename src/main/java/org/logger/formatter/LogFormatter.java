package org.logger.formatter;

import org.logger.model.LogEvent;

public interface LogFormatter {
    public String format(LogEvent event);
}
