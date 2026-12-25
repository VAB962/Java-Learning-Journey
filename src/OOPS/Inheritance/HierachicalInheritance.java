package OOPS.Inheritance;

class parantcommon{
    void test(){
        System.out.println("I am your Father");
    }
}
class child1 extends parantcommon {
    void test1(){
        System.out.println("I am your son1");
    }
}

class child2 extends parantcommon{
    void test2(){
        System.out.println("I am your son2");
    }
}

public class HierachicalInheritance {

    public static void main(String[] args) {

        HierachicalInheritance obj = new HierachicalInheritance();
        child2 obj1 = new child2();

        obj1.test2();
        obj1.test();
    }
}
