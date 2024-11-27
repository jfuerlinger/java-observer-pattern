package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SmsNotifier {

    private final Logger logger = LogManager.getLogger(SmsNotifier.class);

    public void notifyBySms(Post post) {
        logger.info("send sms for '{}'...", post.getSubject());
    }
}
