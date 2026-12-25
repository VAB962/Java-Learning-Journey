package String;

import java.util.Scanner;

public class Stringprog {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your City Name :");
        String name = sc.nextLine().toLowerCase().trim();
        if(name.equals("Maharashtra"))
        {
            System.out.println("Ram Ram Bhau");
        }
        else if (name.equals("chennai"))
        {
            System.out.println("Hello , Vadakamm..");
        }
        else if (name.equals("Punjab"))
        {
            System.out.println("Ram Ram Saryanu...");
        }
        else
        {
            System.out.println("please enter the right city name");
        }
    }
}
