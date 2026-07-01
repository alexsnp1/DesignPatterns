package Facade.second;

public class Light implements ElectronicDevice {
    @Override
    public void turnOn() {
        System.out.println("Light is turning on");
    }
    @Override
    public void turnOff() {
        System.out.println("Light is turning off");
    }
}
