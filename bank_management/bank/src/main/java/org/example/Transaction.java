package org.example;

import java.time.LocalDateTime;

public class Transaction {
    private double amount;
    private TransactionType type;
    private LocalDateTime date;

public Transaction(double amount, TransactionType type){
    this.amount=amount;
    this.type = type;
    this.date =  LocalDateTime.now();
}


    public TransactionType gettype(){
        return type;
    }

    public LocalDateTime getdatetime(){
    return date;
    }

    public double getamount(){
    return amount;
    }


}
