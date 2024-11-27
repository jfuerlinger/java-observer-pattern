package at.htlleonding.observerdemo.model;

import java.util.Date;
import java.util.Objects;
import java.util.UUID;

public class Post implements  Comparable<Post>{
    private final UUID id;
    private final String subject;
    private final String content;
    private final Date createdAt;

    public Post(String subject, String content) {
        this.id = UUID.randomUUID();
        this.subject = subject;
        this.content = content;
        this.createdAt = new Date();
    }

    public UUID getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public String getContent() {
        return content;
    }

    public Date getCreatedAt() {
        return (Date) createdAt.clone();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Post post = (Post) o;
        return Objects.equals(id, post.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public int compareTo(Post o) {
        return createdAt.compareTo(o.createdAt);
    }

    @Override
    public String toString() {
        return "Post{" +
                "subject='" + subject + '\'' +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
