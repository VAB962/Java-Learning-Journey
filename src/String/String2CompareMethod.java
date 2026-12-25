package String;

public class String2CompareMethod {

    public static void main(String args[])
    {
        String s1 = new String("Football");
        String s2 = new String("Football");

        String s3 = "Football";
        String s4 = "Football";

        System.out.println(s1 == s2); // false
        System.out.println(s1 == s3); // false

        System.out.println(s1 == s4); // false
        System.out.println(s3 == s4); // true
    }

    //1. (s1 == s2): From the memory diagram, since both reference variables s1 and s2 are pointing to the different
    // objects. Therefore, it will return false.
    //2. (s1 == s3): It will also return false because both are pointing to the different objects.
    //3. (s1 == s4): It returns false.
    //4. (s3 == s4): Since both s3 and s4 are pointing to the same object. Therefore, it will return true.
}
