package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;

public interface MyObserver {
    public void sendNotification(Post post);
}
