package String;

public class stringlowAndUpCase {

    public static void main(String[] args) {

        String s1 = new String ("durga");
        String s2 = s1.toUpperCase();               //this  DURGA will create in heap area and with new refrence
        String s3 = s1.toLowerCase();         //but it is lower case it will remain as it is existing objc will reused

        System.out.println(s1==s2);     //false
        System.out.println(s1==s3);     //true


    }
}
