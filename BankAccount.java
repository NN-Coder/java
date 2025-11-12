import java.util.*;
import java.lang.*;
import java.io.*;

public class BankAccount {
    
    private String name;
    private int number;
    private double balance;

    public BankAccount() {
        //no parameter constructor
        //no initialization
    }
    
    public BankAccount(String nameInit, int numberInit, double balanceInit) {
        this.name = nameInit;
        this.number = numberInit;
        this.balance = balanceInit;
    }
    
    public BankAccount(String nameInit, int numberInit) {
        this.name = nameInit;
        this.number = numberInit;
        this.balance = 0;
    }
    
    public String getName() {
        return this.name;
    }

    public int getNumber() {
        return this.number;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setName(String nameNew) {
        this.name = nameNew;
    }

    public void setNumber(int numberNew) {
        this.number = numberNew;
    }

    public void setBalance(double balanceNew) {
        this.balance = balanceNew;
    }
    
    public void withdraw(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
        }
    }
    
    public void deposit(double amount) {
        this.balance += amount;
    }

    public String toString() {
        return "Name: " + this.getName() + ", Number: " + this.getNumber() + ", Balance: " + this.getBalance() + ".";
    }
    
    public static void main(String args[]) {
        BankAccount acc1 = new BankAccount("Bob", 942716903, 374.56);
        acc1.deposit(34.21);
        acc1.withdraw(219.48);
        System.out.println(acc1);
        BankAccount acc2 = new BankAccount("Sally", 942716903);
        acc2.deposit(93.25);
        acc2.withdraw(10.99);
        System.out.println(acc2);
    }
}


