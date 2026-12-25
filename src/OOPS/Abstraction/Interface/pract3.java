package OOPS.Abstraction.Interface;

interface India {
    void food();
}

interface Maharashtra {
    void food();
}

public class pract3 implements India , Maharashtra {

    @Override
    public void food() {
        System.out.printf("Person eats traditional food");
    }

    public static void main(String[] args) {
        pract3 obj = new pract3();
        obj.food();
    }
}


