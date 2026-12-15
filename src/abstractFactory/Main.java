package abstractFactory;

public class Main {
    public static void main(String[] args) {
        PizzaStore newYorkPizzaStore = new NYPizzaStore();
        PizzaStore chicagoPizzaStore = new ChicagoPizzaStore();

        newYorkPizzaStore.orderPizza("Veggie");
        chicagoPizzaStore.orderPizza("Clams");


    }
}
