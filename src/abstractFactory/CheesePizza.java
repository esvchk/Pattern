package abstractFactory;

public class CheesePizza extends Pizza{

    PizzaIngridientFactory pizzaIngridientFactory;

    public CheesePizza(PizzaIngridientFactory pizzaIngridientFactory) {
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
    }
}
