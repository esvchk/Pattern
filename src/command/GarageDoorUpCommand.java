package command;

public class GarageDoorUpCommand implements Command{

    GarageDoor garageDoor;

    public GarageDoorUpCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    @Override
    public void execute() {
        garageDoor.up();
        System.out.println("Garage door up");
        garageDoor.lightsOn();
        System.out.println("Garage lights on");
    }

//    @Override
//    public void undo() {
//        garageDoor.down();
//        garageDoor.lightsOff();
//    }
}
