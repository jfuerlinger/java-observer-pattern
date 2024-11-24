package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EmailNotifier {

    public final Logger logger = LogManager.getLogger(EmailNotifier.class);

    public void notifyByEmail(Post post) {
        logger.info("send email for '{}'...", post.getSubject());
    }
}
