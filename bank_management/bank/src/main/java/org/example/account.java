package org.example;

import java.util.ArrayList;
import java.util.List;

public class account {
    private int userid;
    private String name;
    private String hashedpin;
    private AccountStatus status =  AccountStatus.ACTIVE;
    private double Balance;
    private List<Transaction> transactions = new ArrayList<>();

    public account(int userid, String name, int pin, double Balance) {
        this.Balance = Balance;
        this.userid = userid;
        this.name = name;
        this.hashedpin = PinUtil.hashPin(String.valueOf(pin));

    }

public void setstatus(AccountStatus status){
        this.status = status;
}

public AccountStatus getstatus(){
        return status;
}
    public double getbalance(){
        return Balance;
    }

    public int getid(){
        return userid;
    }

   public boolean verifypin(int pin){
        return hashedpin.equals(PinUtil.hashPin(String.valueOf(pin)));
   }

    public void setbalance(double Balance){
        this.Balance = Balance;
    }
    public void addtransaction(Transaction transactions){
        this.transactions.add(transactions);
    }

    public List<Transaction> gettransaction(){
return transactions;
    }


}
