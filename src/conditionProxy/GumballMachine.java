package conditionProxy;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class GumballMachine extends UnicastRemoteObject implements GumballMachineRemote{
    State hasQuarter;
    State noQuarter;
    State sold;
    State winner;
    State soldOut;
    String location;
    private static final long serialVersionUID = 2L;


    State state;
    int count = 0;

   public GumballMachine(String location, int numberGumballs) throws RemoteException{
       hasQuarter = new HasQuarterState(this);
       noQuarter = new NoQuarterState(this);
       sold = new SoldState(this);
       winner = new WinnerState(this);
       this.count = numberGumballs;
       this.location = location;
       if (numberGumballs > 0) {
           state = noQuarter;
       } else {
           state = soldOut;
       }
   }

   void insertQuarter(){
       state.insertQuarter();
   }

   void ejectQuarter(){
       state.ejectQuarter();
   }

   void turnCrank(){
       state.turnCrank();
       state.dispense();
   }

    public void setState(State state) {
        this.state = state;
    }

    void releaseBall(){
        System.out.println("A gumball comes rolling out the slot");
        if (count != 0) {
            count = count - 1;
        }
    }


    void refill(int count){
       this.count += count;
        System.out.println("Loading new gumballs");
        state.refill();
    }

    public State getHasQuarter() {
        return hasQuarter;
    }

    public State getNoQuarter() {
        return noQuarter;
    }

    public State getSold() {
        return sold;
    }

    public State getWinner() {
        return winner;
    }

    public State getSoldOut() {
        return soldOut;
    }

    public State getState() {
        return state;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String getLocation() throws RemoteException {
        return location;
    }

    @Override
    public String toString() {
        return "GumballMachine{" +
                "hasQuarter=" + hasQuarter +
                ", noQuarter=" + noQuarter +
                ", sold=" + sold +
                ", winner=" + winner +
                ", soldOut=" + soldOut +
                ", location='" + location + '\'' +
                ", state=" + state +
                ", count=" + count +
                '}';
    }
}
