package decorator;

public class DarkRoast extends Bevarage{

    public DarkRoast() {
        description = "Dark roast coffee";
    }

    @Override
    public double cost() {
        return 0.99;
    }
}
