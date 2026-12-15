package observer;

public interface Subject {
    void registerObs(Observer observer);
    void removeObs(Observer observer);
    void notifyAllObs();
    void measurementChanged();
    void setMeasurments(float temp,float humid, float press);
}
