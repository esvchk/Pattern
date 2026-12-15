package command;

public class GarageDoorDownCommand implements Command {
    GarageDoor garageDoor;


    public GarageDoorDownCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }


    @Override
    public void execute() {
        garageDoor.down();
        System.out.println("Garage door down");
        garageDoor.lightsOff();
        System.out.println("Garage lights off");
    }

//    @Override
//    public void undo() {
//        garageDoor.lightsOn();
//        garageDoor.up();
//    }
}
