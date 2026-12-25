package String;

public class heapvsscp {

    public static void main(String[] args) {
        String s1 = new String("you cannot change me");      //here we created object so it will go to heap area
        String s2 = new String("you cannot change me");      //this yccm go to scp but no one pointing
        System.out.println(s1 == s2);

        String s3 = "yccm";                                   //s3 directly pointing to yccm litral and it is in scp
        System.out.println(s1 == s3);

        String s4 = "yccm";                                   //s4 directly pointing to yccm litral and it is in scp
        System.out.println(s3 == s4);

        String s5 = "yc" + "cm";              //yc and cm are constant so they will get add same as s3
        System.out.println(s4 == s5);

        String s6 = "yc";                   // this s6 will go to scp
        String s7 = s6 + "cm";               // cm is normal constant litral so it will go to scp but full yccm s7
        System.out.println(s4 == s7);         // will go to heap and s4 in scp and s7 in heap so false

        final String s8 = "yc";    //yc is constant so scp so it will become same as s5
        String s9 = s8 + "cm";
        System.out.println(s4==s9);
    }

}
