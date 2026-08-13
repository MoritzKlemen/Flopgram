package beans;

public class Post {
    protected String description;
    protected int likes;
    protected int comments;

    public Post(String description, int likes, int comments) {
        this.description = description;
        this.likes = likes;
        this.comments = comments;
    }


}
