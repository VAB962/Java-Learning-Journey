package OOPS.Casting;

public class NarrowingCast {

    public static void main(String[] args){

        int a = 100000;
        byte b = (byte) a;                   //syntax of narrow
        short s = (short) a;            // { datatype variablename = (datatype which u want to convert) variable name;}

        // byte < short < int < float < double
        System.out.println("print the byte value"+b);
        System.out.println("print the short value"+s);
    }
}       // Narrow casting is nothing but from large datatype value fit in smaller datatype so
        // in manycase dataloss chances occer
