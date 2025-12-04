package at.htlleonding.observerdemo.notification;

import java.util.ArrayList;
import java.util.List;

public class Subject<T> {
    private final List<Observer<T>> observers = new ArrayList<Observer<T>>();

    public void subscribe(Observer<T> observer) {
        // validate that observer is not null and is not already list
        observers.add(observer);
    }

    public void unsubscribe(Observer<T> observer) {
        // checks: not null and in list
        observers.remove(observer);
    }

    protected void update(T item) {
        for (Observer<T> observer : observers) {
            observer.notify(item);
        }
    }
}
