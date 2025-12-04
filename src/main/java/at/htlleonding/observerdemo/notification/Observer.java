package at.htlleonding.observerdemo.notification;

public interface Observer<T> {
    public void notify(T item);
}
