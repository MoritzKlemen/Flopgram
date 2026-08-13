package beans;

public class VideoPost extends Post {
    private int lenght;

    public VideoPost(String description, int likes, int comments, int length) {
        super(description, likes, comments);
        this.lenght = length;
    }

    public int getLenght() {
        return lenght;
    }
}
