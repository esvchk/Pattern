package observer;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

public class WeatherData extends Observable {
    private ArrayList<Observer> observers;
    private float temp;
    private float press;
    private float humid;

    public WeatherData() {
    }

    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }


    public void setMeasurments(float temp, float humid, float press) {
        this.temp = temp;
        this.humid = humid;
        this.press = press;
        measurementsChanged();
    }

    public float getTemp() {
        return temp;
    }

    public float getPress() {
        return press;
    }

    public float getHumid() {
        return humid;
    }
}
