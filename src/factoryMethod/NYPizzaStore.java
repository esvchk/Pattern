package factoryMethod;

import factoryMethod.pizzaFeel.ChicagoCheesePizza;
import factoryMethod.pizzaFeel.ChicagoPepperoniPizza;
import factoryMethod.pizzaFeel.ChicagoVegiPizza;

public class NYPizzaStore extends PizzaStore{

    @Override
    public Pizza createPizza(String type) {
        if (type.equals("Cheese")) {
            return new ChicagoCheesePizza();
        } else if (type.equals("Pepperoni")) {
            return new ChicagoPepperoniPizza();
        } else if (type.equals("Vegitable")) {
            return new ChicagoVegiPizza();
        } else
            return null;
    }
}
