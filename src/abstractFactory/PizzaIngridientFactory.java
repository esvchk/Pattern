package abstractFactory;

public interface PizzaIngridientFactory {

    Dough createDough();
    Cheese createCheese();
    Pepperoni createPepperoni();
    Sauce createSauce();
    Veggies[] createVeggies();
    Clams createClams();

}
