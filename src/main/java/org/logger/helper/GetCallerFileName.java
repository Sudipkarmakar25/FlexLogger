package org.logger.helper;

public class GetCallerFileName {

    public static String getCallerFileName() {

        StackTraceElement[] stack =
                Thread.currentThread().getStackTrace();

        for (StackTraceElement element : stack) {

            String className = element.getClassName();

            if (className.startsWith("java.")) continue;

            if (className.startsWith("org.logger.logger")) continue;
            if (className.startsWith("org.logger.factory")) continue;
            if (className.startsWith("org.logger.writer")) continue;
            if (className.startsWith("org.logger.formatter")) continue;
            if (className.startsWith("org.logger.helper")) continue;

            return element.getFileName();
        }

        return "Unknown";
    }
}