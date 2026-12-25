package OOPS.Inheritance;

public class Inheritance extends parent1 {         //in inhertance method syntax     (child extends parents)
                                            // this is child class who is getting data from parents
    int salary = 10000;

    void dum(){
         System.out.println("this method is present in inheritamce");
    }

    public static void main (String[] args){

        Inheritance obj = new Inheritance();

        obj.dum();
        obj.rodies();
        System.out.println("the children age is "+ obj.age);
    }
}

class parent1{                      // this is parant class from which data can be asscess by child class using extends

    int age = 10;

    void rodies(){
        System.out.println("this method is present in parant1 class");
    }
}
