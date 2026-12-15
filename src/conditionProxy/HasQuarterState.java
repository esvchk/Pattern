package conditionProxy;

import java.util.Random;

public class HasQuarterState implements State{
    GumballMachine gumballMachine;
    Random random = new Random(System.currentTimeMillis());


    public HasQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    @Override
    public void insertQuarter() {
        System.out.println("Quarter already inside");
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Return quarter");
        gumballMachine.setState(gumballMachine.getNoQuarter());
    }

    @Override
    public void turnCrank() {
        System.out.println("Turning crank");
        int winner = random.nextInt(10);
        if ((winner == 0) && (gumballMachine.getCount() > 1) ) {
            gumballMachine.setState(gumballMachine.getWinner());
        } else {
            gumballMachine.setState(gumballMachine.getSold());
        }
    }

    @Override
    public void dispense() {
        System.out.println("Turn the crank first");
    }

    @Override
    public void refill() {
        System.out.println("nothing");
    }

}
