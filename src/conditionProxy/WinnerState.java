package conditionProxy;

public class WinnerState implements State {

    GumballMachine gumballMachine;

    public WinnerState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Please wait your award");
    }

    @Override
    public void ejectQuarter() {
        System.out.println("You cannot return quarter");
    }

    @Override
    public void turnCrank() {
        System.out.println("Your gumballs already rolling out!");
    }

    @Override
    public void dispense() {
        gumballMachine.releaseBall();
        if (gumballMachine.getCount() == 0) {
            gumballMachine.setState(gumballMachine.getSoldOut());
        } else {
            gumballMachine.releaseBall();
            System.out.println("YOU ARE WINNER");
            if (gumballMachine.getCount() > 0) {
                gumballMachine.setState(gumballMachine.getNoQuarter());
            } else {
                System.out.println("Out of gumballs");
                gumballMachine.setState(gumballMachine.getSoldOut());
            }
        }
    }

    @Override
    public void refill() {
        System.out.println("nothing");
    }

}
