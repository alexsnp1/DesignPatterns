package Singleton.second;

public class Logger {
    private static Logger logger;
    private Logger() {
    }
    public static Logger getInstance() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }
    public void LogInfo(String message) {
        System.out.println("Info log: " + message);
    }
    public void LogWarning(String message) {
        System.out.println("Warning log: " + message);
    }
    public void LogError(String message) {
        System.out.println("Error log: " + message);
    }
}
