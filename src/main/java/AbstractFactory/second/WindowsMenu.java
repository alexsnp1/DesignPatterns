package AbstractFactory.second;

public class WindowsMenu implements Menu{
    @Override
    public void paint() {
        System.out.println("render a Windows menu");
    }
}
