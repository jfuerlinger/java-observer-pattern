package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;

import java.util.ArrayList;

public abstract class MySubject {
    protected ArrayList<MyObserver> observers = new ArrayList<>();

    public void addObserver(MyObserver observer) {
        // check if not null
        // check if not already in observer collection
        observers.add(observer);
    }

    public void removeObserver(MyObserver observer) {
        // check if realy in observers collection
        // check if not null
        observers.remove(observer);
    }

    public void notify(Post post) {
        for (MyObserver observer : observers) {
            observer.sendNotification(post);
        }
    }
}
