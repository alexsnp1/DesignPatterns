package AbstractFactory.second;

public class MacOsWindow implements Window{
    @Override
    public void paint() {
        System.out.println("render a Mac OS window");
    }
}
