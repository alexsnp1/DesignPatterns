package AbstractFactory.second;

public class WindowsButton implements Button{

    @Override
    public void paint() {
        System.out.println("render a Windows button");
    }
}
