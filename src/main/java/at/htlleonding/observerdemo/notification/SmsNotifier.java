package at.htlleonding.observerdemo.notification;

import at.htlleonding.observerdemo.model.Post;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SmsNotifier implements Observer<Post> {

    private final Logger logger = LogManager.getLogger(SmsNotifier.class);

    @Override
    public void notify(Post item) {
        System.out.println("send sms for '"+ item.getSubject() + "'..." );
    }
}
