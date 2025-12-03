package at.htlleonding.observerdemo.notification;

import java.util.ArrayList;

public class Subject<T> {

    protected final ArrayList<Observer<T>> observers = new ArrayList<Observer<T>>();

    public void addObserver(Observer<T> observer) {
        // check if observer isn't already in list and not null
        observers.add(observer);
    }

    public void removeObserver(Observer<T> observer) {
        // check if observer is in list and ist not null
        observers.remove(observer);
    }

    public void notifyObservers(T post) {
        for (Observer observer : observers) {
            // check if observer <> NULL
            observer.notify(post);
        }
    }
}
