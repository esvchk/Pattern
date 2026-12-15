package factoryMethod;

public class Main {

    public static void main(String[] args) {
        PizzaStore pizzaStore = new NYPizzaStore();
        PizzaStore pizzaStore1 = new ChicagoPizzaStore();

        Pizza pizza = pizzaStore.orderPizza("Cheese");
        System.out.println("Ethan ordered " + pizza.getName() + "\n");
        Pizza pizza1 = pizzaStore1.orderPizza("Cheese");
        System.out.println("Joel ordered " + pizza1.getName() + "\n");
    }
}
