package Facade.second;

public class Conditioner implements ElectronicDevice{
    @Override
    public void turnOn() {
        System.out.println("Conditioner is turning on");
    }

    @Override
    public void turnOff() {
        System.out.println("Conditioner is turning off");
    }
}
