package OOPS.Abstraction.Interface;

interface ll{
    void locks();
                        // it is no body because it is default abstract method
    void eat();
}

interface ww{

    void seen();
}

public class MultipleInterface implements ll , ww {

    @Override
    public void locks() {
        System.out.printf("ll method get implemented");
    }

    @Override
    public void seen() {
        System.out.printf("ww method get implemented");
    }

     @Override
    public void eat(){
         System.out.printf("ll method get implemented");
     }
}
