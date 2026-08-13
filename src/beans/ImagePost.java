package beans;

public class ImagePost extends Post{
    private String resolution;

    public ImagePost(String description, int likes, int comments, String resolution) {
        super(description, likes, comments);
        this.resolution = resolution;
    }

    public String getResolution() {
        return resolution;
    }
}
