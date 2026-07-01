package Singleton.first;

public class LogSettings {
    private int logLevel;
    private String pathToLog;

    public LogSettings(int logLevel, String pathToLog) {
        this.logLevel = logLevel;
        this.pathToLog = pathToLog;
    }

    public int getLogLevel() {
        return logLevel;
    }

    public String getPathToLog() {
        return pathToLog;
    }

    @Override
    public String toString() {
        return "LogSettings{" +
                "logLevel=" + logLevel +
                ", pathToLog='" + pathToLog + '\'' +
                '}';
    }
}
