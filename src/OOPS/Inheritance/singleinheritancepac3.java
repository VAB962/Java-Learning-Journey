package OOPS.Inheritance;

class BankAccount{
    void deposit(){
        System.out.println("i have deposited my money");
    }
}
class SavingsAccount extends BankAccount{
    void calculateInterest(){
        System.out.println("I have calculated my interset");
    }
}

public class singleinheritancepac3 {

    public static void main(String[] args){

        SavingsAccount obj = new SavingsAccount();

        obj.deposit();
        obj.calculateInterest();
    }
}
