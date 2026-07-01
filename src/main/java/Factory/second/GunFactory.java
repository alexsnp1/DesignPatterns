package Factory.second;

public class GunFactory extends WeaponFactory{
    @Override
    Weapon createWeapon() {
        return new Gun();
    }
}
