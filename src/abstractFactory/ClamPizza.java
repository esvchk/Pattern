package abstractFactory;

public class ClamPizza extends Pizza{
    PizzaIngridientFactory pizzaIngridientFactory;

    public ClamPizza(PizzaIngridientFactory pizzaIngridientFactory) {
        this.pizzaIngridientFactory = pizzaIngridientFactory;
    }

    @Override
    void prepare() {
        System.out.println("Preparing " + name);
        dough = pizzaIngridientFactory.createDough();
        System.out.println(dough);
        sauce = pizzaIngridientFactory.createSauce();
        System.out.println(sauce);
        cheese = pizzaIngridientFactory.createCheese();
        System.out.println(cheese);
        clams = pizzaIngridientFactory.createClams();
        System.out.println(clams);
    }


}
