package abstractFactory;

public class NYPizzaIngridientFactory implements PizzaIngridientFactory{
    @Override
    public Dough createDough() {
        return new ThinCrustDough();
    }

    @Override
    public Cheese createCheese() {
        return new ReggianoCheese();
    }

    @Override
    public Pepperoni createPepperoni() {
        return new SlicedPepperoni();
    }

    @Override
    public Sauce createSauce() {
        return new MarinaraSauce();
    }

    @Override
    public Veggies[] createVeggies() {
        return new Veggies[]{new Onion(),new Garlic(),new Mushroom(),new RedPepper()};
    }

    @Override
    public Clams createClams() {
        return new FreshClams();
    }
}
