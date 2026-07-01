package Builder.second;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Character elf = game.createElf();
        Character ogre = game.createOgre();
        System.out.println(ogre);
        System.out.println(elf);
    }

}
