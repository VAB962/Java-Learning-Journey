
package String;

public class StringEquals {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer(5);
        // Creates an empty StringBuffer with capacity 5.
        // Capacity = 5, Length = 0.

        String s = "";
        // Creates an empty String.

        if (sb.equals(s))
        // StringBuffer does not override equals().
        // It compares object references.
        // String can compare with string only
        // Therefore, condition is FALSE.
        {
            System.out.println("match 1");
        }

        else if (s.equals(sb.toString()))
        // Converts StringBuffer into String.
        // sb.toString() returns an empty String "".
        // String overrides equals() and compares content.
        // Both contents are empty, so condition is TRUE.
        {
            System.out.println("match 2");
        }

        else {
            System.out.println("no match");
        }
    }
}
