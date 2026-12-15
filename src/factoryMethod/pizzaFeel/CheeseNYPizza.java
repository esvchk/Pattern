package factoryMethod.pizzaFeel;

import factoryMethod.NYPizzaStyle;
import factoryMethod.Pizza;

public class CheeseNYPizza extends Pizza{

    public CheeseNYPizza() {
        name = "NY Style Sauce and cheese pizza";
        dough = "Thin crust dough";
        sauce = "Marinara sauce";

        toppings.add("Grated Reggiano Cheese");
    }
}
