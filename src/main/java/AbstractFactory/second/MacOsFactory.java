package AbstractFactory.second;

public class MacOsFactory implements GUIFactory{

    @Override
    public Button createButton() {
        return new MacOsButton();
    }

    @Override
    public Window createWindow() {
        return new MacOsWindow();
    }

    @Override
    public Menu createMenu() {
        return new MacOsMenu();
    }
}
