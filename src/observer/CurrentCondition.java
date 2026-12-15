package observer;
import java.util.Observer;
import java.util.Observable;
public class CurrentCondition implements Observer,DisplayElement{
   private float humid;
   private float temp;
   Observable observable;

    public CurrentCondition(Observable observable) {
        this.observable = observable;
        observable.addObserver(this);
    }

    @Override
    public void display() {
        System.out.println("Current conditions - " + temp + " degrees " + humid + " % humidity" );
    }

    @Override
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData){
            WeatherData weatherData = (WeatherData) obs;
            this.temp = weatherData.getTemp();
            this.humid = weatherData.getHumid();
            display();
        }
    }
}
