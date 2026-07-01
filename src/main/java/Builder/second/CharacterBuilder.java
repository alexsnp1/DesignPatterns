package Builder.second;

public class CharacterBuilder {
    private double health;
    private double damage;
    private double armor;
    private double magic;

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

    public CharacterBuilder setHealth(double health) {
        this.health = health;
        return this;
    }

    public CharacterBuilder setDamage(double damage) {
        this.damage = damage;
        return this;
    }

    public CharacterBuilder setArmor(double armor) {
        this.armor = armor;
        return this;
    }

    public CharacterBuilder setMagic(double magic) {
        this.magic = magic;
        return this;
    }
    public Character build() {
        return new Character(this);
    }
}
