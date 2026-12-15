package abstractFactory;

public class ChicagoPizzaIngridientFactory implements PizzaIngridientFactory{
    @Override
    public Dough createDough() {
        return new ThickCrustDough();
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
        return new PlumTomatoSauce();
    }

    @Override
    public Veggies[] createVeggies() {
        return new Veggies[]{new Spinach(),new EggPlant(),new BlackOlives()};
    }

    @Override
    public Clams createClams() {
        return new FrozenClams();
    }
}
