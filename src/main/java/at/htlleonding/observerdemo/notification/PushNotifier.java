package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PushNotifier implements Observer<Post> {

    private final Logger logger = LogManager.getLogger(PushNotifier.class);

    @Override
    public void notify(Post post) {
        logger.info("send push message for '{}'...", post.getSubject());
    }
}
