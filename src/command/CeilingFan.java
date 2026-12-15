package command;

public class CeilingFan {

    String room;
    public static final int HIGH = 3;
    public static final int MEDIUM = 2;
    public static final int LOW = 1;
    public static final int OFF = 0;
    int speed;



    public CeilingFan(String room) {
        this.room = room;
        speed = OFF;
    }

    public void medium(){
        speed = MEDIUM;
        System.out.println("medium speed mode");
    }

    public void low(){
        speed = LOW;
        System.out.println("low speed mode");
    }

    public void off(){
        speed = OFF;
        System.out.println("off mode");
    }

    public void high(){
        speed = HIGH;
        System.out.println("high speed mode");
    }

    public void on(){}

    public int getSpeed(){
        return speed;
    }

}
