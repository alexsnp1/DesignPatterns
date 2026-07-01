package Factory.first;

public class BicycleCreator extends VehicleFactory{

    @Override
    public Bicycle createVehicle() {
        return new Bicycle();
    }
}
