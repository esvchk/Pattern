package iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class PancakeHouseMenu implements Menu {
    ArrayList<MenuItem> menuItems;

    public PancakeHouseMenu() {
        menuItems = new ArrayList<>();

        addItem("K&B Pancake breakfast","Pancakes with scrambled eggs and toast",true,2.99);
        addItem("Regular Pancake breakfast", "Pancakes with fried eggs,sausage",false,2.99);
        addItem("Blueberry pancakes","Pancakes made with fresh blueberries", true,3.49);
        addItem("Waffles", "Waffles with your choice of blueberries or strawberries",true,3.59);
    }

    public void addItem(String name,String description,
                        boolean isVegetarian, double price){
        MenuItem menuItem = new MenuItem(name,description,price,isVegetarian);

        menuItems.add(menuItem);
    }

    public Iterator<MenuItem> createIterator(){
        return menuItems.iterator();
    }
}
