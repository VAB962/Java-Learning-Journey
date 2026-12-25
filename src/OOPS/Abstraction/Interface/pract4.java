package OOPS.Abstraction.Interface;

interface A {
    void show(int x);
}

interface B {
    void show(int x);
    void show(int x, int y);
}

public class pract4 implements A , B {

    @Override
    public void show(int x) {

        if (x > 0){
            System.out.printf("It is positive");
        } else if (x<0) {
            System.out.printf("It is negative");
        }else {
            System.out.printf("It is zero");
        }

    }

    @Override
    public void show(int x, int y) {
        if (x>y){
            System.out.printf("The x is greater "+x);
        }else {
            System.out.printf("The y is greater "+y);
        }
    }

    public static void main(String[] args) {
        pract4 obj = new pract4();
        obj.show(20);
        obj.show(40 , 60);
    }
}
