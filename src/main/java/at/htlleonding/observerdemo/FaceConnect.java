package at.htlleonding.observerdemo;

import at.htlleonding.observerdemo.model.Post;
import at.htlleonding.observerdemo.notification.*;
import at.htlleonding.observerdemo.notification.Observer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;

public class FaceConnect extends Subject<Post> {

    private static final Logger logger = LogManager.getLogger(FaceConnect.class);

    private final Map<UUID, Post> posts = new TreeMap<UUID, Post>();

    public void publishPost(Post post) {
        posts.put(post.getId(), post);

        logger.info("Publishing post: {}", post);

        notifyObservers(post);
    }

}
