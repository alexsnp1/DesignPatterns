package Factory.first;

public class Main {
    public static void main(String[] args) {
        VehicleFactory vehicle;
        String word = "bicycle";
        if ("car".equals(word)) {
            vehicle = new CarCreator();
        } else {
            vehicle = new BicycleCreator();
        }
        vehicle.createVehicle().move();
    }
}
