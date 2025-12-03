package at.htlleonding.observerdemo;

import at.htlleonding.observerdemo.model.Post;
import at.htlleonding.observerdemo.notification.MyObserver;
import at.htlleonding.observerdemo.notification.MySubject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;

public class FaceConnect extends MySubject {

    private static final Logger logger = LogManager.getLogger(FaceConnect.class);

    private final Map<UUID, Post> posts= new TreeMap<UUID, Post>();;

    public void publishPost(Post post) {
        posts.put(post.getId(), post);

        logger.info("Publishing post: {}", post);
        notify(post);
    }

    public Collection<Post> getPostsSortedByCreatedAt() {
        return posts.values();
    }
}
