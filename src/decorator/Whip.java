package decorator;

public class Whip extends CondimentDecorator{
    Bevarage bevarage;

    public Whip(Bevarage bevarage) {
        this.bevarage = bevarage;
    }

    @Override
    public String getDescription() {
        return bevarage.getDescription() + ", Whip";
    }

    @Override
    public double cost() {
        return 0.1 + bevarage.cost();
    }
}
