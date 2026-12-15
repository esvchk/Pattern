package conditionProxy;

public class SoldOutState implements State{

    GumballMachine gumballMachine;

    public SoldOutState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Sorry out of gumballs");
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Nothing to return");
    }

    @Override
    public void turnCrank() {
        System.out.println("You cannot get a gumball machine is empty");
    }

    @Override
    public void dispense() {
        System.out.println("Nothing to dispense");
    }

    @Override
    public void refill() {
        gumballMachine.setState(gumballMachine.getNoQuarter());
    }


}
