package abstractFactory;

public class ChicagoPizzaStore extends PizzaStore{
    @Override
    protected Pizza createPizza(String item) {
        Pizza pizza = null;
        PizzaIngridientFactory ingridientFactory = new ChicagoPizzaIngridientFactory();
        if (item.equals("Cheese")) {
            pizza = new CheesePizza(ingridientFactory);
            pizza.setName("Chicago Style Cheese Pizza");
        } else if (item.equals("Veggie")) {
            pizza = new VeggiePizza(ingridientFactory);
            pizza.setName("Chicago Style Style Veggie Pizza");
        } else if (item.equals("Clams")) {
            pizza = new ClamPizza(ingridientFactory);
            pizza.setName("Chicago Style Style Clam Pizza");
        } else if (item.equals("Pepperoni")) {
            pizza = new PepperoniPizza(ingridientFactory);
            pizza.setName("Chicago Style Style Pepperoni Pizza");
        }
        return pizza;
    }
}
