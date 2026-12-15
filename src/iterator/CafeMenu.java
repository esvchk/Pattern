package iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CafeMenu implements Menu{

    HashMap<String,MenuItem> menuItems = new HashMap<>();

    public CafeMenu() {
        addItem("Veggie burger and air fries", "Veggie burger on whole wheat bun, lettuce, tomato and fries",
                true,3.99);
        addItem("Soup of the day", "A cup of the soup of the day with a side salad",
                false,3.69);
        addItem("Burrito","A large burrito with a whole pinto beans, salsa, guacamole",true,4.29);
    }

    @Override
    public Iterator<MenuItem> createIterator() {
        return menuItems.values().iterator();
    }

    public void addItem(String name,String description,boolean isVegetarian,double price){
        MenuItem menuItem = new MenuItem(name, description, price, isVegetarian);
        menuItems.put(menuItem.getName(),menuItem);
    }

}
