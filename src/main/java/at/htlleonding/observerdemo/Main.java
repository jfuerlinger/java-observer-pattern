package at.htlleonding.observerdemo;

import at.htlleonding.observerdemo.model.Post;
import at.htlleonding.observerdemo.notification.EmailNotifier;
import at.htlleonding.observerdemo.notification.Observer;
import at.htlleonding.observerdemo.notification.SmsNotifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        FaceConnect faceConnect = new FaceConnect();

        Observer<Post> emailNotifier = new EmailNotifier();
        Observer<Post> smsNotifier = new SmsNotifier();

        faceConnect.subscribe(emailNotifier);
        faceConnect.subscribe(smsNotifier);

        faceConnect.publishPost(new Post("My first post", "This is my very creative content for my first post!"));

        faceConnect.unsubscribe(emailNotifier);

        faceConnect.publishPost(new Post("My second post", "This is my very creative content for my second post!"));

    }
}