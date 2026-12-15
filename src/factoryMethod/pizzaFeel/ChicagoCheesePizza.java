package factoryMethod.pizzaFeel;

import factoryMethod.ChicagoPizzaStyle;
import factoryMethod.Pizza;

public class ChicagoCheesePizza extends Pizza {
    public ChicagoCheesePizza() {
        name = "Chicago style Deep Dish Cheese pizza";
        dough = "Extra Thick crust dough";
        toppings.add("Shredded mozzarella cheese");

    }

    @Override
    public void cut() {
        System.out.println("Cutting the pizza into square slices");
    }
}
