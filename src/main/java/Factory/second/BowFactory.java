package Factory.second;

public class BowFactory extends WeaponFactory{
    @Override
    Weapon createWeapon() {
        return new Bow();
    }
}
