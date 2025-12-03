package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SmsNotifier implements  MyObserver {

    private final Logger logger = LogManager.getLogger(SmsNotifier.class);

    @Override
    public void sendNotification(Post post) {
        logger.info("send sms for '{}'...", post.getSubject());
    }
}
