package OOPS.Constructor;

public class bankaccount {

    String accountholder;
    int balance;

    bankaccount (String accountholder , int balance){

        this.accountholder = accountholder;
        this.balance = balance;
    }

    void display(){

        System.out.println("Account Holder :"+accountholder);
        System.out.println("Balance :"+balance);
    }

    public static void main(String[] args) {

        bankaccount s1 = new bankaccount("vishal", 500000);
        bankaccount s2 = new bankaccount("raj", 100000);


    System.out.println("Account 1:");
    s1.display();

    System.out.println("Account 2:");
    s2.display(); }
}