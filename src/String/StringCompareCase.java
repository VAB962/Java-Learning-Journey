package String;

public class StringCompareCase {

    //Basically, Java provides us three general ways by which we can compare between two strings.
    //By equals() method
    //By = = operator (double equal operators)
    //By compareTo() method.

    // equals() method

    public static void main(String[] args) {

        // Creating two string literals.
        String s1 = "Hello";
        String s2 = "Hello";

        // Creating two string objects with values "Good bye" and "Hello".
        String s3 = new String("Good bye");
        String s4 = new String("Hello");

        // Compares the content of s1 and s2 using the equals method.
        System.out.println(s1.equals(s2)); // true because content and case is same.

        // Compares the content of s1 and s3 using the equals method.
        System.out.println(s1.equals(s3)); // false because the content is different.

        // Compares the content of s1 and the argument 'args'.
        System.out.println(s1.equals(args)); // false because 'args' is not equal to "Hello".

        // Compares the content of s1 and a null value.
        System.out.println(s1.equals(null)); // false because null is not equal to "Hello".

        // Compares the content of s2 and s4 using the equals method and if-else statement.
        // Since s2 and s4 have the same content ("Hello"), it prints "Both strings are equal".
        if (s2.equals(s4))
        {
            System.out.println("Both strings are equal");
        }
        else {
            System.out.println("Both strings are unequal");
        }
    }
    class raj{
        public static void main(String args[])
        {
            String s6 = "GOOD BYE";
            String s7 = new String("Good bye");

            // This statement will print false because content is the same, but the case is different.
            System.out.println(s6.equals(s7));

            // This statement will print true because the content is the same
            // due to ignoring differences in letter casing (uppercase or lowercase).
            System.out.println(s6.equalsIgnoreCase(s7));
        }

    }
}
