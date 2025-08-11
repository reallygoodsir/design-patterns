package patterns.gof.behavioral.cor;

public class Main {
    public static void main(String[] args) {
        Logger errorLogger = new ErrorLogger();
        Logger debugLogger = new DebugLogger();
        Logger infoLogger = new InfoLogger();

        // Set the chain: INFO → DEBUG → ERROR
        infoLogger.setNext(debugLogger);
        debugLogger.setNext(errorLogger);

        // Send messages
        infoLogger.logMessage(Logger.INFO, "This is an info message.");
        infoLogger.logMessage(Logger.DEBUG, "This is a debug message.");
        infoLogger.logMessage(Logger.ERROR, "This is an error message.");
    }
}
