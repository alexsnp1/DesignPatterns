package Builder.second;

public class Character {
    private double health;
    private double damage;
    private double armor;
    private double magic;

    public Character(CharacterBuilder builder) {
        this.health = builder.getHealth();
        this.damage = builder.getDamage();
        this.armor = builder.getArmor();
        this.magic = builder.getMagic();
    }

    public double getHealth() {
        return health;
    }

    public double getDamage() {
        return damage;
    }

    public double getArmor() {
        return armor;
    }

    public double getMagic() {
        return magic;
    }

    @Override
    public String toString() {
        return "Character{" +
                "health=" + health +
                ", damage=" + damage +
                ", armor=" + armor +
                ", magic=" + magic +
                '}';
    }
}
