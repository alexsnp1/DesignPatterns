package Builder.second;

public class Game {
    public Character createOgre() {
        return new CharacterBuilder()
                .setArmor(10)
                .setDamage(20)
                .setHealth(100)
                .setMagic(0)
                .build();
    }
    public Character createElf() {
        return new CharacterBuilder()
                .setMagic(50)
                .setArmor(5)
                .setDamage(30)
                .setHealth(50)
                .build();
    }
}
