package OOPS.Inheritance;

class Device{
    String brand = "Samsung";
    void powerOn(){
        System.out.println("My name is Vicky");
    }
}

class Phone extends Device{
    void makeCall(){
        System.out.println("My salary is 50000");
    }
}

class SmartPhone extends Phone{
    void browseInternet(){
        System.out.println("I manage a team");
    }
}


public class Multilevelinheritanvcepac2 {

    public static void main(String[] args){

        SmartPhone obj = new SmartPhone();

        System.out.println("my brand value"+ obj.brand);
        obj.powerOn();
        obj.makeCall();
        obj.browseInternet();
    }

}
