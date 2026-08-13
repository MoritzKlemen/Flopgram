package io;

import beans.Account;
import beans.Post;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileAccess {
    private static String PATH_ACCOUNT_CSV = "res/accounts.csv";
    private static String PATH_POSTS_CSV = "res/posts.csv";

    public static List<Account> loadAccounts() throws IOException {
        List<Account> accounts = new ArrayList<>();
         String username;
         String email;
         String bio;
         int follower;
         List<Post> posts = new ArrayList<>();



        List<String> linesAccounts = Files.readAllLines(Path.of(PATH_ACCOUNT_CSV));
        List<String> linesPosts = Files.readAllLines(Path.of(PATH_POSTS_CSV));

        for(int i = 1; i < linesAccounts.size(); i++){
            String[] parts = linesAccounts.get(i).split(",");
            username = parts[0];
            email = parts[1];
            bio = parts[2];
            follower = Integer.parseInt(parts[3]);

            Account account = new Account(username, email, bio, follower,posts);

            accounts.add(account);


        }

        return accounts;

    }


}
