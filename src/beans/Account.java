package beans;

import java.util.List;

public class Account{
    private String username;
    private String email;
    private String bio;
    private int follower;
    private List<Post> posts;

    public Account(String username, String email, String bio, int follower, List<Post> posts) {
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.follower = follower;
        this.posts = posts;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public int getFollower() {
        return follower;
    }

    public String getEnhancedOutput(){
        StringBuilder output1 = new StringBuilder("Username: " + username + " - " + bio);
        System.out.println("-".repeat(20));

        for(int i = 0; i < posts.size(); i++){
            if(posts.get(i) instanceof ImagePost imagePost){
                String output2 = "[IMAGE] " + ((ImagePost) posts.get(i)).description + " (" + ((ImagePost) posts.get(i)).likes + " / " + ((ImagePost) posts.get(i)).comments +") - " +   ((ImagePost) posts.get(i)).getResolution();
                output1.append(output2);
            }else if(posts.get(i) instanceof VideoPost videoPost){
                String output2 = "[VIDEO] " + ((VideoPost) posts.get(i)).description + " (" + ((VideoPost) posts.get(i)).likes + " / " + ((VideoPost) posts.get(i)).comments +") - " +   ((VideoPost) posts.get(i)).getLenght();
                output1.append(output2);
            }
        }

        return output1.toString();
    }

}
