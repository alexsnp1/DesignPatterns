package Singleton.second;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.LogInfo("Information");
        logger.LogWarning("WARNING");
        logger.LogError("Error");
    }
}
