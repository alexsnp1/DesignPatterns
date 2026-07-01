package AbstractFactory.first;

public class Main {
    public static void main(String[] args) {
        String style = "classic";
        FurnitureFactory factory;

        if ("classic".equals(style)) {
            factory = new ClassicFactory();
        } else {
            factory = new ModernFactory();
        }
        factory.createChair().showDescription();
        factory.createTable().showDescription();
    }
}
