package OOPS.Constructor;

public class Firstprog {

    String name;
    int age;

    Firstprog(String name , int age)                //constructor
    {
        this.name=name;
        this.age=age;
    }

    public static void main(String[] args) {
        Firstprog obj = new Firstprog("vishal",21);         //constructor initialized
        Firstprog obj1= new Firstprog("samadhan",40);
        System.out.println(obj.name+" "+obj.age);
        System.out.println(obj1.name+" "+obj1.age);
    }
}
