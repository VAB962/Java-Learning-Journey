package OOPS.Inheritance;

class animal{
    void eat(){
        System.out.println("Dog can eat");
    }
}

class Dog extends animal{
    void bark(){
        System.out.println("Dog can Bark");
    }
}

public class singleinheritancepac1 {

    public static void main(String[] args){

        Dog obj = new Dog();

        obj.eat();
        obj.bark();
    }


}
