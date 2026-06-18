package Ex3;

import java.util.List;

public class Sujeito {
    private List<Observer> observers;

    public Sujeito(List<Observer> ob) {
        observers = ob;
    }
    void addObserver(Observer observer) {
        observers.add(observer);
    }
    void notifyObservers(double temperatura, double umidade, double rajadasVento) {
        for (Observer ob : observers) {
            ob.update(temperatura, umidade, rajadasVento);
        }
    }
}
