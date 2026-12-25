package String;

import java.util.Locale;

public class StringSomeMethods {

    public static void main(String[] args) {

        String s = "";
        System.out.println(s.isEmpty());   // It will return true because string is empty this is isEmpty method.

        String s1 = "Hello";
        System.out.println(s1.length()); // 5 returns the number of characters in the string s this method for
                                         // countng the length

        String s2="Kava";
        System.out.println(s2.replace('K', 'J')); // The returned string will be "Java".in this it
                                                                    // replace the letter

        String s3  = "Vicky";
        System.out.println(s3.toUpperCase()); // in this method it use upcase the word or sentence

        String s4  = "VICKY";
        System.out.println(s3.toLowerCase()); // in this method it use lowcase the word or sentence

        String s5 = "   Hello Java   ";
        System.out.println(s5.trim());  //The trim() method in Java is used to remove extra spaces from the beginning
                                        // and ending of a String.

        String s6 = "Java Technology";
        System.out.println(s6.substring(5)); //The substring(int startIndex) method is used to extract a part
                            // of a String starting from the specified index and continuing up to the end of the String.

        String s7 = "Java Technology";
        System.out.println(s7.substring(0, 6));  //The substring(startIndex, endIndex) method extracts a part of a
                                                        // String between the specified starting and ending indexes.


        String s8 = "Java Technology";
        System.out.println(s8.contains("Java")); //true
        System.out.println(s8.contains("Tech")); //true
        System.out.println(s8.contains("Python")); //false    //The contains() method is used to check whether a
                                                // particular sequence of characters is present inside a String or not.


        String s9 = "Java Technology";

        System.out.println(s9.endsWith("Technology")); //true  //The endsWith() method checks whether a String ends
                                                                // with the given sequence of characters.
        System.out.println(s9.endsWith("Java")); //false
        System.out.println(s9.startsWith("Java")); //true
        System.out.println(s9.startsWith("Tech")); //false
        System.out.println(s9.startsWith("java")); //false because of casesensitive  //The startsWith() method checks
                                                    // whether a String starts with the given sequence of characters.


        String s10 = "Java is Java Programming";
        System.out.println(s10.indexOf("Java")); //0  because java start with 0 index
        System.out.println(s10.indexOf("is")); //5 is word start with 5 index
        System.out.println(s10.indexOf("Python")); //-1 python is not in the string so it is -1
        // The indexOf() method is used to find the first occurrence (starting index) of a given String inside another
        // String.
        System.out.println(s10.lastIndexOf("Java")); //8, because the last "Java" starts at index 8.
        System.out.println(s10.lastIndexOf("is")); // 5, because "is" occurs only once.
        System.out.println(s10.lastIndexOf("Python")); // -1, because it is not present.
        // The lastIndexOf() method is used to find the last occurrence (starting index) of a given String inside another
        // String.
    }

}
