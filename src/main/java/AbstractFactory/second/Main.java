package AbstractFactory.second;

public class Main {
    public static void main(String[] args) {
        String os = "Mac";
        GUIFactory factory;

        if ("Mac".equals(os)) {
            factory = new MacOsFactory();
        } else {
            factory = new WindowsFactory();
        }
        factory.createButton().paint();
        factory.createMenu().paint();
        factory.createWindow().paint();
    }
}
