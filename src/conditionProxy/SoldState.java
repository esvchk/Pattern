package conditionProxy;

public class SoldState implements State{

    GumballMachine gumballMachine;

    public SoldState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Please wait for a gumball");
    }

    @Override
    public void ejectQuarter() {
        System.out.println("You have been already pay for gumball");
    }

    @Override
    public void turnCrank() {
        System.out.println("You can have only one gumball for one turn");
    }

    @Override
    public void dispense() {
        gumballMachine.releaseBall();
        if (gumballMachine.getCount() > 0){
            gumballMachine.setState(gumballMachine.getNoQuarter());
        } else {
            System.out.println("Gumball machine is empty now");
            gumballMachine.setState(gumballMachine.getSoldOut());
        }
    }

    @Override
    public void refill() {
        System.out.println("nothing");
    }


}
