package singleton;

public class ChocolateBoiler {
    private boolean isEmpty;
    private boolean isBoiled;
    private static ChocolateBoiler instance;

    private ChocolateBoiler() {
        isEmpty = true;
        isBoiled = false;
    }

    public static ChocolateBoiler getInstance(){
        if (instance == null) {
            instance = new ChocolateBoiler();
        }
        return instance;
    }

    public ChocolateBoiler fill(){
        if (instance == null) {
            instance = new ChocolateBoiler();
        } else
            return instance;
        return null;
    }



}
