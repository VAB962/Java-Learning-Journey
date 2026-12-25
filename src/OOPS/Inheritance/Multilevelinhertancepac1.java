package OOPS.Inheritance;

class person{
    void showName(){
        System.out.println("My name is Vicky");
    }
}

class Employee extends person{
    void showSalary(){
        System.out.println("My salary is 50000");
    }
}

class Manager extends Employee{
    void manageTeam(){
        System.out.println("I manage a team");
    }
}



public class Multilevelinhertancepac1 {

    public static void main(String[] args){

        Manager obj = new Manager();

        obj.showName();
        obj.showSalary();
        obj.manageTeam();
    }
}
