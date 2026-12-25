package Conditionalstatments;

public class switchcase {

    public static void main (String[] args){


        int size = 42;

        switch (size) {

            case 28:
                System.out.println("Size is Extra small");
                break;
            case 30:
                System.out.println("Size is small");
                break;
            case 32:
                System.out.println("Size is Medium");
                break;
            case 34:
                System.out.println("Size is Large");
                break;
            case 36:
                System.out.println("Size is Extra Large");
                break;
            case 38:
                System.out.println("Size is Double Extra Large");
                break;
            default:
                System.out.println("Please provide Correct size");
        }
    }
}
