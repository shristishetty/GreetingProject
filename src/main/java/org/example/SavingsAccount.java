package org.example;

public class SavingsAccount {

    double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
//            balance-=1;
            System.out.println("Withdrawn: "+ amount+"\nBalance: "+balance);
        }
        else{
            System.out.println("Insufficient");
        }

    }

    public void deposit(double amount){
        balance+=amount;
        System.out.println("Deposit: "+amount+"\nBalance: "+balance);
    }

    public double getBalance(){
        return balance;
    }

}
