package factoryMethod;

import factoryMethod.pizzaFeel.CheeseNYPizza;
import factoryMethod.pizzaFeel.PepperoniNYPizza;
import factoryMethod.pizzaFeel.VegiNYPizza;

public class ChicagoPizzaStore extends PizzaStore{
    @Override
    public Pizza createPizza(String type) {
        if (type.equals("Cheese")) {
            return new CheeseNYPizza();
        } else if (type.equals("Pepperoni")) {
            return new PepperoniNYPizza();
        } else if (type.equals("Vegitable")) {
            return new VegiNYPizza();
        } else
            return null;
    }
}
