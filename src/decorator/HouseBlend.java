package decorator;

public class HouseBlend extends Bevarage{

    public HouseBlend() {
        description = "House blend coffee";
    }

    @Override
    public double cost() {
        return 0.89;
    }
}
