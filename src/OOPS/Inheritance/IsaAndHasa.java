package OOPS.Inheritance;

public class IsaAndHasa {

    public static void main(String[] args){


    class Car{
        void start (){
            System.out.printf("I have my car");
        }
    }
    class Tata extends Car {
        Car car = new Car();
    }
        Tata car = new Tata();
        car.start();

    }
}
