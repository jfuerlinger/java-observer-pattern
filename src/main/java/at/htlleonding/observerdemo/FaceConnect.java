package at.htlleonding.observerdemo;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

public class FaceConnect {

    private static final Logger logger = LogManager.getLogger(FaceConnect.class);

    private final Map<UUID, Post> posts;

    public FaceConnect() {
        this.posts = new TreeMap<UUID, Post>();
    }

    public void publishPost(Post post) {
        posts.put(post.getId(), post);

        notifyAboutPost(post);
    }

    private void notifyAboutPost(Post post) {
        logger.info("send email for '{}'...", post.getSubject());
        logger.info("send sms for '{}'...", post.getSubject());
    }

    public Collection<Post> getPostsSortedByCreatedAt() {
        return posts.values();
    }
}
