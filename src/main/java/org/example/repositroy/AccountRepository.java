package org.example.repositroy;

import org.example.entity.Account;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AccountRepository {

    public void saveAccount(Account account){
        List<Account> list = getAccounts();
        list.add(account);
        saveAccounts(list);
    }


    public void saveAccounts(List<Account> cards){
        try {
            FileOutputStream fileOutputStream = new FileOutputStream("src/main/resources/account.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(cards);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }



    public List<Account> getAccounts(){
        try {
            FileInputStream fileInputStream = new FileInputStream(new File("src/main/resources/account.txt"));
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<Account> list = (List<Account>) objectInputStream.readObject();

            return list;

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }



    {
        if (getAccounts()==null){
            List<Account> list = new ArrayList<>();
            saveAccounts(list);
        }
    }
}
