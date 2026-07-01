package AbstractFactory.second;

public class WindowsWindow implements Window{
    @Override
    public void paint() {
        System.out.println("render a Windows window");
    }
}
