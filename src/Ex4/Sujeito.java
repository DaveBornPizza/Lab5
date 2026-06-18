package Ex4;

import java.util.ArrayList;
import java.util.List;

public class Sujeito {
    private List<Observer> observers;

    public Sujeito(List<Observer> obs) {
        observers = obs;
    }

    public void addObserver(Observer ob) {
        observers.add(ob);
    }
    public void removeObserver(Observer ob) {
        observers.remove(ob);
    }
    public void notifyObservers(Acao a) {
        List<Observer> copia = new ArrayList<>(observers); // cópia para não remover um
        for (Observer ob : copia) {
            ob.update(a);
        }
    }
}
