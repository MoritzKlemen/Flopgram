package bl;

import beans.Account;
import io.FileAccess;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AccountManager {
    private List<Account> allAccounts;
    private List<Account> shownAccounts;

    public List<Account> getShownAccounts() {
        return shownAccounts;
    }

    public int init() throws IOException {
        allAccounts = FileAccess.loadAccounts();
        shownAccounts = new ArrayList<>(allAccounts);

        return allAccounts.size();
    }

    public Account findAccountByUsername(String username){
        for(int i = 0; i < shownAccounts.size(); i++){
            if(shownAccounts.get(i).getUsername().equals(username)){
                return shownAccounts.get(i);
            }
        }
        return null;
    }

    public void filterByFollower(int minimum){
        shownAccounts.clear();
        for(int i = 0; i < allAccounts.size(); i++){
            Account account = allAccounts.get(i);

            if(account.getFollower() >= minimum){
                shownAccounts.add(account);
            }
        }
    }

    public void sortAccountsByName(){
        shownAccounts.sort(new Comparator<Account>() {
            @Override
            public int compare(Account o1, Account o2) {
                return o2.getUsername().compareTo(o1.getUsername());
            }
        });
    }
}
