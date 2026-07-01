package Factory.second;

public class Gun implements Weapon {

    @Override
    public void attack() {
        System.out.println("Open fire with a gun");
    }
}
