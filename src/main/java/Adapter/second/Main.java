package Adapter.second;

public class Main {
    public static void main(String[] args) {
        Distance kilometers = new Kilometers();
        Distance adapter = new MilesToKilometersAdapter(new Miles());
        System.out.println(kilometers.calculate(10));
        System.out.println(adapter.calculate(10));
    }
}

