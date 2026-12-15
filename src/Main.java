import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
    Duck[] ducks = {new Duck("1",2),new Duck("2",3),
            new Duck("3",4),new Duck("4",1)};

        System.out.println("before sorting");
        display(ducks);
        Arrays.sort(ducks);
        System.out.println("after sorting");
        display(ducks);



    }
    public static void display(Duck[] ducks){
        for (Duck duck : ducks){
            System.out.println(duck);
        }
    }


}