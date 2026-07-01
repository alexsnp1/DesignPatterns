package AbstractFactory.second;

public class MacOsButton implements Button{
    @Override
    public void paint() {
        System.out.println("render a Mac OS button");
    }
}
