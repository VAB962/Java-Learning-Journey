package String;

public class String3CompareMethod {

    public static void main(String args[])
    {
        String s1 = "mumbai";
        String s2 = "mumbai";
        String s3 = "ranchi";
        String s4 = "pune";
        String s5 = " "; // Empty string.

        // This statement will print 0 because both are equal.
        System.out.println(s1.compareTo(s2));

        // This statement will print -5 because 'm' is 5 times lower than 'm'.
        System.out.println(s1.compareTo(s3));

        // This statement will print -3 because 'm' is 3 times lower than 'p'.
        System.out.println(s1.compareTo(s4));

        // This statement will print 2 because 'r' is 2 times greater than 'p'.
        System.out.println(s3.compareTo(s4));

        // This statement will print 4 because there are 4 characters in pune, whereas empty string has no characters.
        System.out.println(s4.compareTo(s5));
    }

    //In this output will be in integer
    //isme ye first later ko compare karta he unke no se aur agar first letter same rahe to second letter ko compare
    //karta he

    //s1.compareTo(s2); where s1 and s2 are two reference variables of string literals.
    //➲ If s1 = = s2, this method returns zero. It means that two strings are equal.
    //➲ If s1 > s2, +ve value. It means that the first string is lexicographically greater than the second string.
    //➲ If s1 < s2, -ve value. It means that the first string is lexicographically less than the second string.

}
