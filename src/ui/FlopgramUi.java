package ui;

import beans.Account;
import bl.AccountManager;

import java.io.IOException;
import java.util.Scanner;

public class FlopgramUi {
    Scanner scanner = new Scanner(System.in);
    AccountManager accountManager = new AccountManager();

    public void showMenu(){
        int choice;
            System.out.println("-------------- Menu --------------");
            System.out.println("1.) Show All Accounts");
            System.out.println("2.) Show Posts of Account");
            System.out.println("3.) Filter Accounts By Follower");
            System.out.println("4.) Sort Accounts By Name");
            System.out.println("5.) Exit Application");
    }

    public void init() throws IOException {
        int ammount = accountManager.init();
        System.out.println("Successfully loaded " + ammount + "Accounts");
    }


    public int getUserChoice(){
        int choice;
        do{
            showMenu();
            System.out.println("Enter your Choice: ");
            choice = scanner.nextInt();

            if(choice < 1 || choice > 5){
                System.out.println("Invalid choice!");
            }
        }while(choice < 1 || choice > 5);
        return choice;
    }



    public void onShowAllAccounts() {
        for (int i = 0; i < accountManager.getShownAccounts().size(); i++) {

            Account account = accountManager.getShownAccounts().get(i);

            System.out.println(
                    account.getEmail() + " | "
                            + account.getUsername() + " | "
                            + account.getBio() + " | "
                            + account.getFollower() + " followers"
            );
        }
    }

    public void onShowPostsOfAccount(){
        scanner.nextLine();
        System.out.print("Enter a username: ");
        String username = scanner.nextLine();

        Account account = accountManager.findAccountByUsername(username);
        if (account == null) {
            System.out.println("Account not found!");
        } else {
            System.out.println(account.getEnhancedOutput());
        }
    }

    public void onFilterByFollower() {
        System.out.print("Enter Minimum Amount Of Follower: ");
        int follower = scanner.nextInt();

        while (follower < 0) {
            System.out.println("Follower amount cannot be negative!");
            System.out.print("Enter Minimum Amount Of Follower: ");
            follower = scanner.nextInt();
        }

        accountManager.filterByFollower(follower);
    }

    public void onSortByName() {
        accountManager.sortAccountsByName();

        System.out.println("Sorted Values By Name!");
    }

    static void main(String[] args) {

        FlopgramUi ui = new FlopgramUi();

        try {
            ui.init();

            boolean running = true;

            while (running) {

                int choice = ui.getUserChoice();

                switch (choice) {

                    case 1:
                        ui.onShowAllAccounts();
                        break;

                    case 2:
                        ui.onShowPostsOfAccount();
                        break;

                    case 3:
                        ui.onFilterByFollower();
                        break;

                    case 4:
                        ui.onSortByName();
                        break;

                    case 5:
                        running = false;
                        break;
                }
            }
            

        } catch (IOException e) {
            System.out.println("Error while loading files!");
        }
    }
}
