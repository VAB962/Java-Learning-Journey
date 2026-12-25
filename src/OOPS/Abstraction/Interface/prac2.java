package OOPS.Abstraction.Interface;

interface Bank {
    void withdraw(int amount);
}

interface Account {
    void deposit(int amount);
}

public class prac2 implements Bank , Account{



    int balance = 5000;

    @Override
    public void deposit(int amount) {

        balance = balance + amount;

    }

    @Override
    public void withdraw(int amount) {


        if (balance >= amount){
            balance = balance - amount;
            System.out.printf("Remaning balance"+balance);
        }else {
            System.out.printf("Insufficent balance");
        }
    }

    public static void main(String[] args) {
        prac2 obj = new prac2();
        obj.withdraw(3000);
        obj.deposit(2000);
        obj.withdraw(10000);
    }

}
