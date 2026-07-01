package Factory.second;

public class Main {
    public static void main(String[] args) {
        WeaponFactory weapon;
        String word = "bow";
        if ("gun".equals(word)) {
            weapon = new GunFactory();
        } else if ("bow".equals(word)) {
            weapon = new BowFactory();
        } else {
            weapon = new SwordFactory();
        }
        weapon.createWeapon().attack();
    }
}
