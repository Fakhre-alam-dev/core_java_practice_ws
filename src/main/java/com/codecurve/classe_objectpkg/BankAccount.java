package com.codecurve.classe_objectpkg;

public class BankAccount {
    private String owner;
    private Long accountNumber;
    private Double balance;

    public BankAccount(String owner, Long accountNumber, Double balance) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    public String getOwner() {
        return owner;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public Double getBalance() {
        return balance;
    }


    public String deposit(Double amount){
        balance=balance+amount;
        return amount+": deposited successfully";
    }


    public String withdraw(Double amount){

        if(amount>balance){
            throw new IllegalArgumentException("its not good to withdraw");
        }
        balance=balance-amount;

        return amount+": withdrawn successfully";
    }

    public Double fetchBalance(){
        return getBalance();
    }






    @Override
    public String toString() {
        return "BankAccount{" +
                "owner='" + owner + '\'' +
                ", accountNumber=" + accountNumber +
                ", balance=" + balance +
                '}';
    }

    public static void main(String[] args) {
        BankAccount hdfc=new BankAccount("alam",78967777L,888d);
        System.out.println(hdfc.deposit(700d));
        System.out.println(hdfc.fetchBalance());
        System.out.println(hdfc.withdraw(2d));
        System.out.println(hdfc.getBalance());

    }

}
