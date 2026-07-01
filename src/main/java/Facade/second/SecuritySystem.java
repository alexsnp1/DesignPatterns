package Facade.second;

public class SecuritySystem implements ElectronicDevice {
    @Override
    public void turnOn() {
        System.out.println("Security System is turning on");
    }
    @Override
    public void turnOff() {
        System.out.println("Security System is turning off");
    }
}
