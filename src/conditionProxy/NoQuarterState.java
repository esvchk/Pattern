package conditionProxy;

public class NoQuarterState implements State{

    private static final long serialVersionUID = 2L;

    transient GumballMachine gumballMachine;

    public NoQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Putting quarter inside");
        gumballMachine.setState(gumballMachine.getHasQuarter());
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Nothing to return");
    }

    @Override
    public void turnCrank() {
        System.out.println("Put a quarter first");
    }

    @Override
    public void dispense() {
        System.out.println("You need put a quarter and turn a crank");
    }

    @Override
    public void refill() {

    }


}
