package OOPS.Constructor;

public class pac3 {

    String name;
    int age ;

    pac3(String name , int age){
        this.name = name ;
        this.age = age ;

    }

    public static void main(String[] args) {

        pac3 s1 = new pac3("vishal",12);
        pac3 s2 = new pac3("vikas",24);
    }
}
