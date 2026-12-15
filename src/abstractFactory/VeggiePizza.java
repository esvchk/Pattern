package abstractFactory;

import java.util.Arrays;

public class VeggiePizza extends Pizza{
    PizzaIngridientFactory pizzaIngridientFactory;

    public VeggiePizza(PizzaIngridientFactory pizzaIngridientFactory) {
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
        veggies = pizzaIngridientFactory.createVeggies();
        System.out.println(Arrays.toString(veggies));
    }
}
