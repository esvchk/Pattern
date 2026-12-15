package decorator;

public class Main {

    public static void main(String[] args) {
        Bevarage bevarage = new Espresso();
        System.out.println(bevarage.getDescription() + " $" + bevarage.cost());

        Bevarage bevarage2 = new DarkRoast();
        bevarage2 = new Mocha(bevarage2);
        bevarage2 = new Mocha(bevarage2);
        bevarage2 = new Whip(bevarage2);
        System.out.println(bevarage2.getDescription() + " $" + bevarage2.cost());

        Bevarage bevarage3 = new HouseBlend();
        bevarage3 = new Soy(bevarage3);
        bevarage3 = new Mocha(bevarage3);
        bevarage3 = new Whip(bevarage3);
        System.out.println(bevarage3.getDescription() + " $" + bevarage3.cost());

    }

}
