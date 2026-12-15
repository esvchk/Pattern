package abstractFactory;

import java.util.Arrays;

public abstract class Pizza {
    String name;
    Dough dough;
    Cheese cheese;
    Sauce sauce;
    Veggies[] veggies;
    Pepperoni pepperoni;
    Clams clams;

    abstract void prepare();

    void bake(){
        System.out.println("Bake for 25 min aat 350");
    }

    void cut(){
        System.out.println("Cutting pizza into diagonal slices");
    }

    void box(){
        System.out.println("Place pizza in official Pizza Store box");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "name='" + name + '\'' +
                ", dough=" + dough +
                ", cheese=" + cheese +
                ", sauce=" + sauce +
                ", veggies=" + Arrays.toString(veggies) +
                ", pepperoni=" + pepperoni +
                ", clams=" + clams +
                '}';
    }
}
