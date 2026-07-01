package Singleton.first;

public class Main {
    public static void main(String[] args) {
        ConfigurationManager manager = ConfigurationManager.getInstance();
        System.out.println(manager.showDatabaseParameters());
        System.out.println(manager.showLogSettings());
        System.out.println(manager.showPathToFiles());
    }
}
