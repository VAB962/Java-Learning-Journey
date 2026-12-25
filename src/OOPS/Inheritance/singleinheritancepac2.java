package OOPS.Inheritance;

class vehical{
    void start(){
        System.out.println("I have a vehical");
    }
}

class Car extends vehical{
    void drive(){
        System.out.println("I am driving a car ");
    }
}

public class singleinheritancepac2 {

    public static void main(String[] args){

        Car obj = new Car();

        obj.start();
        obj.drive();
    }
}
