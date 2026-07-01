package Singleton.first;

public class ConfigurationManager {
    private static ConfigurationManager manager;
    private DatabaseParameters parameters = new DatabaseParameters("/url/2", "User", "1234");
    private LogSettings settings = new LogSettings(2, "/users/log/path");
    private PathToFiles path = new PathToFiles("/another/path");
    private ConfigurationManager() {
    }

    public static ConfigurationManager getInstance() {
        if (manager == null) {
            manager = new ConfigurationManager();
        }
        return manager;
    }
    public DatabaseParameters showDatabaseParameters() {
        return  parameters;
    }
    public LogSettings showLogSettings() {
        return  settings;
    }
    public PathToFiles showPathToFiles() {
        return  path;
    }


}
