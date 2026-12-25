package OOPS.Casting;

public class Widening {

    public static void main(String[] args) {

        byte b = 100;
        short s = b ;                           //Syntax for widening casting
        int i = b ;             // { datatype variablename =  variable name from which u add value;}

        System.out.println("print the byte value"+s);
        System.out.println("print the short value"+i);
    }
}                           // widening casting is done automatically in this using java
                // in this casting from smaller datatype value goes to larger datatype so no datalass in this casting