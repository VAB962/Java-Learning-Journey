
package String;

public class StringheapAndScp {

    public static void main(String[] args) {

        StringBuffer sb1 = new StringBuffer("Durga");
        // Creates a StringBuffer object in Heap memory.
        // "Durga" is used to initialize the StringBuffer.
        // StringBuffer is mutable.

        String str1 = sb1.toString();
        // Converts StringBuffer content into a String.
        // Creates a new String object containing "Durga".
        // This String is not automatically stored in SCP.

        String str2 = str1;
        // Copies the reference of str1 into str2.
        // No new String object is created.
        // Both references point to the same String object.

        System.out.println(str1 == str2);
        // == compares object references.
        // Both references point to the same object.
        // Therefore, output is true.
    }
}
