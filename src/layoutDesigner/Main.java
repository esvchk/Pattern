package layoutDesigner;

public class Main {
    public static void main(String[] args) {
        MenuComponent pancakeMenu = new Menu("Pancake Menu","Breakfast");
        MenuComponent dinerMenu = new Menu("Dinner Menu","Lunch");
        MenuComponent cafeMenu = new Menu("Cafe Menu","Dinner");
        MenuComponent dessertMenu = new Menu("Dessert Menu","Dessert");

        MenuComponent allMenus = new Menu("All menus", "All menus combined");
        allMenus.add(pancakeMenu);
        allMenus.add(dinerMenu);
        allMenus.add(cafeMenu);

        dinerMenu.add(new MenuItem("Pasta","Spaghetti with Marinara sauce and a slice of sourdough bread",
                3.89,true));

        dinerMenu.add(dessertMenu);

        dessertMenu.add(new MenuItem("Apple pie","Apple pie with a flakey crust, topped with vanilla icecream"
        ,1.89,true));

        Waitress waitress = new Waitress(allMenus);

        waitress.printVeggieMenu();
    }
}
