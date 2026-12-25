package OOPS.Abstraction;

abstract class p1{

    abstract void m1();

    abstract void m2();
}

abstract class p2 extends p1{

    abstract void m3();

    @Override
    void m1() {                     //in multilevel method if any method get implemented no need to implement it again
        System.out.printf("If any method get implemented in one class no need to implement it again");
    }
}

public class moreAbstraction extends p2{

    @Override
    void m2() {
        System.out.printf("one method implemented");
    }

    @Override
    void m3() {
        System.out.printf("other method implemented %d",90);
    }
}
