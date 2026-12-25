package AccessModifiers;

class parent {
    void test (){
        System.out.println("i am parent");
    }

    private void test1(){
        System.out.println("I am child");
    }

    protected void test2(){
        System.out.println("I am dumm");
    }

    public static void main(String[] args) {
        parent obj1 = new parent();
        obj1.test1();                                  // this is private method this is done in class so this can run
    }
}


public class PrivayeInheritance extends parent {



    public static void main(String[] args) {
        PrivayeInheritance obj = new PrivayeInheritance();
        obj.test();                              // this is default method it can run out side the class
        obj.test2();                            // this is protected method so it can run outside the calss


    }


}
