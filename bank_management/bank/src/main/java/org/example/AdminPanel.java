package org.example;

public class AdminPanel {
    private int adminid = 12345;
    private String pass  = "1234";

    private accountrepo storage;

    public AdminPanel(accountrepo storage){
        this.storage=storage;
    }





    public boolean verifyadmin(int id, String pass){
     return this.adminid == id && this.pass.equals(pass);
    }

    public void freezeacc(int data){
        account acc  = storage.findbyid(data);

        if(acc == null){
            System.out.println("no accounts found");
            return;
        }
        else{
            acc.setstatus(AccountStatus.FROZEN);
            System.out.println("account frozen successfully");
        }

    }


    public void unfreezeid(int data){
        account acc =  storage.findbyid(data);
        if(acc == null){
            System.out.println("no accounts found");
            return;
        }

        else{
            acc.setstatus(AccountStatus.ACTIVE);
            System.out.println("account active successfully");
        }
    }



    public void getaccounts(){
        storage.getall().values().forEach(acc ->
                System.out.println(
                        "AccountID : " + acc.getid() +
                                " | Balance: " + acc.getbalance() +
                                " | Status: " + acc.getstatus()

                ));
    }




}
