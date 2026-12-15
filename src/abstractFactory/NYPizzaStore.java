package abstractFactory;


public class NYPizzaStore extends PizzaStore{
    @Override
    protected Pizza createPizza(String item) {
        Pizza pizza = null;
        PizzaIngridientFactory ingridientFactory = new NYPizzaIngridientFactory();

        if (item.equals("Cheese")) {
            pizza = new CheesePizza(ingridientFactory);
            pizza.setName("New York Style Cheese Pizza");
        } else if (item.equals("Veggie")) {
            pizza = new VeggiePizza(ingridientFactory);
            pizza.setName("New York Style Veggie Pizza");
        } else if (item.equals("Clams")) {
            pizza = new ClamPizza(ingridientFactory);
            pizza.setName("New York Style Clam Pizza");
        } else if (item.equals("Pepperoni")) {
            pizza = new PepperoniPizza(ingridientFactory);
            pizza.setName("New York Style Pepperoni Pizza");
        }
        return pizza;
    }
}
