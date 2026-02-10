package org.example;

import java.time.LocalDate;

public class AccountService {

    private int minbalance = 1000;
    private int maxspend = 5000;

    private accountrepo repository = new accountrepo();


    public void createaccount(int id, String name,int pin, double inibalance){
        if(inibalance < minbalance){
            System.out.println("please deposit an amount of minimum balance of rs." + minbalance);
            return;
        }

        account account = new account(id,name, pin,inibalance);
        repository.addaccount(account);

    }

    public accountrepo getrepository(){
        return repository;
    }


    public void deposit(int accountid, double amount){

        if(repository.findbyid(accountid).getstatus() == AccountStatus.FROZEN){
            System.out.println("ACCOUNT IS FROZRN! PLEASE CONTACT THE BANK MANAGER");
            return;
        }


    if(!validateaccount(accountid)){
        System.out.println("please enter a valid userid");
        return;
    }
        if(!validateamount(amount)){
            return;
        }

    account account = getaccount(accountid);
    account.setbalance(account.getbalance() + amount);
    account.addtransaction(new Transaction( amount,TransactionType.DEPOSIT));

    }



    public void withdraw(int accountid, double amount, int pin){
        if(repository.findbyid(accountid).getstatus() == AccountStatus.FROZEN) {
            System.out.println("ACCOUNT IS FROZRN! PLEASE CONTACT THE BANK MANAGER");
            return;
        }
            if(!validateaccount(accountid)){
        System.out.println("please enter a valid userid");
        return;
        }
        if(!validateamount(amount)){
            return;
        }


        account account = getaccount(accountid);



        if(!account.verifypin(pin)){
            System.out.println("INVALID PIN");
            return;
        }
        if (account.getbalance() < amount) {
            System.out.println("insufficient balance");
            return;
        }

        double todawithdrawn = account.gettransaction().stream()
                        .filter( t -> t.gettype() == TransactionType.WITHDRAW)
                                .filter(t -> t.getdatetime().toLocalDate().equals(LocalDate.now()))
                                        .mapToDouble(t -> t.getamount()).sum();


        if(todawithdrawn + amount > maxspend){
            System.out.println("todays limit exceeded please try again tommorow");
            return;
        }

        account.setbalance(account.getbalance() - amount);
        System.out.println("collect your cash on the cash counter >>");
//        account.gettransaction().add(new Transaction(amount,TransactionType.WITHDRAW));
        account.addtransaction(new Transaction( amount,TransactionType.WITHDRAW));


    }

    public void seetransaction(int accountid){
        if(!validateaccount(accountid)){
            System.out.println("please enter a valid userid");
            return;
        }


        account account = getaccount(accountid);
        account.gettransaction().stream()
                .forEach(t -> System.out.println(
                        "amount: " + t.getamount() + " " +
                                t.gettype() + " at " +
                                t.getdatetime()
                ));

    }



    public boolean validateaccount(int id){
        return repository.exists(id);
    }
    public boolean validateamount(double amount){
        if(amount < 1){
            return false;
        }
       return true;
    }


    public account getaccount(int id){
account account = repository.findbyid(id);
if(account == null){
    System.out.println("account not found");
}
return account;
    }
}
