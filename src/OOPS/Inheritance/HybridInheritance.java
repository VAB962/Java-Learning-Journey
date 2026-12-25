package OOPS.Inheritance;

class sp {
    void test1(){
        System.out.println("hyy");
    }
}
class up extends sp {
    void test2 (){
        System.out.println("why");
    }
}
class cp extends up{
    void test3 (){
        System.out.println("doo");
    }
}
class gp extends up {
    void test3(){
        System.out.println("loop");
    }
}
public class HybridInheritance {

    public static void main(String[] args) {
        gp obj = new gp();
        obj.test3();
        cp obj1 = new cp();
        obj.test1();
        obj.test2();
    }
}
