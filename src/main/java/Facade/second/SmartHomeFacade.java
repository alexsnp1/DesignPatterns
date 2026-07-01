package Facade.second;

public class SmartHomeFacade {
    Conditioner conditioner = new Conditioner();
    Light light = new Light();
    SecuritySystem securitySystem =  new SecuritySystem();

    public void comeBack() {
        light.turnOn();
        conditioner.turnOn();
        securitySystem.turnOff();
    }
    public void goOut() {
        light.turnOff();
        conditioner.turnOff();
        securitySystem.turnOn();
    }
}
