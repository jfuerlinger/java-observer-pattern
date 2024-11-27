package at.htlleonding.observerdemo;

import at.htlleonding.observerdemo.model.Post;
import at.htlleonding.observerdemo.notification.EmailNotifier;
import at.htlleonding.observerdemo.notification.SmsNotifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

public class FaceConnect {

    private static final Logger logger = LogManager.getLogger(FaceConnect.class);

    private final EmailNotifier emailNotifier = new EmailNotifier();
    private final SmsNotifier smsNotifier = new SmsNotifier();

    private final Map<UUID, Post> posts= new TreeMap<UUID, Post>();;

    public void publishPost(Post post) {
        posts.put(post.getId(), post);

        logger.info("Publishing post: {}", post);

        emailNotifier.notifyByEmail(post);
        smsNotifier.notifyBySms(post);
    }

    public Collection<Post> getPostsSortedByCreatedAt() {
        return posts.values();
    }
}
