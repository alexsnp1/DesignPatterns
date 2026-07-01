package Factory.second;

public class SwordFactory extends WeaponFactory{
    @Override
    Weapon createWeapon() {
        return new Sword();
    }
}
