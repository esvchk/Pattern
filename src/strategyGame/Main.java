package strategyGame;

public class Main {
    public static void main(String[] args) {
        Character king = new King();
        Character troll = new Troll();
        king.fight();
        king.setWeaponBehavior(new BowAndArrowBehavior());
        king.fight();
    }
}
