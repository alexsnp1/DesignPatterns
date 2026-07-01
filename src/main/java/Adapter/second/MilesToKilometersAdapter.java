package Adapter.second;

public class MilesToKilometersAdapter implements Distance{
    Miles miles = new Miles();

    public MilesToKilometersAdapter(Miles miles) {
        this.miles = miles;
    }

    @Override
    public double calculate(double mile) {
        return miles.calculateMiles(mile) * 1.609;
    }
}
