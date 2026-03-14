package org.logger.model;

import lombok.*;
import org.logger.level.LoggerLevel;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogEvent {
    private String message;
    private LocalDateTime time;
    private LoggerLevel level;
    private String fileName;
    private String loggerName;
}
