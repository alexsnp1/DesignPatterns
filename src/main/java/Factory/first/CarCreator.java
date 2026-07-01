package Factory.first;

public class CarCreator extends VehicleFactory{
    @Override
    public Car createVehicle() {
        return new Car();
    }
}
