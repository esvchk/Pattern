package command;

public class TV {

    String room;

    public TV(String room) {
        this.room = room;
    }

    void on(){
        System.out.println("TV is on in " + room);
    }
    void off(){
        System.out.println("TV is off in " + room);
    }
}
