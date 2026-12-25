package OOPS.Abstraction;

abstract class Eatingway{
    // In abstraction , we just mention what we are going to do ,
    // but we donnot provide details how were going to do it

    //then we let child class decide how they want to implement it or perform that task

    //because of inheritance we can use abstraction
    abstract void eat();  // to call the method need child class method

    //void eats(){     // it is simple method

   // }
}

//Rule 5:- If concrete or non-abstract class extends abstraction class ,
        // then it is mandatory for that class to provide method implementation of abstract method pf super class .

class Indianway extends Eatingway{

    void eat() {
        System.out.printf("Indian people use handes to eat");
    }
}

class Westenway extends Eatingway{

    void eat() {
        System.out.printf("Westen people use spoon");
    }
}
public class WhyNeedAbstraction {
}
