package Factory.second;

public class Bow implements Weapon{

    @Override
    public void attack() {
        System.out.println("Release arrow from a bow");
    }
}
