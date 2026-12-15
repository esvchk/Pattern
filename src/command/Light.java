package command;

public class Light {

    String room;

    public Light(String room) {
        this.room = room;
    }

    public void on(){
        System.out.println("Lights on in " + room);
    }
    public void off(){
        System.out.println("Lights off in " + room);
    }
}
