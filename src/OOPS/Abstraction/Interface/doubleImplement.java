package OOPS.Abstraction.Interface;

interface india{
    void Eatindia();

    void add(int a , int b);            // in this inteface parantes are constant child take all the feature
                                        // and use it is own way
}

interface weston{
    void Eatweston();

    void add(int a , int b , int c);
}

public class doubleImplement implements india , weston{

    @Override
    public void Eatindia() {
        System.out.printf("Indian eat food with hands");
    }

    @Override
    public void Eatweston() {
        System.out.printf("Weston eat food with soun");
    }

    @Override
    public void add(int a, int b, int c) {
        int d = a + b - c + 100 ;
        System.out.printf("See the ans "+d);
    }

    @Override
    public void add(int a , int b) {
        int c =  a + b - 200;                // in this child have done changes and done what he need like subtract 200
        System.out.printf("additon"+c);
    }
}

class Eatdiffrent implements india {

    @Override
    public void Eatindia() {
        System.out.printf("they eat aslo with soun");
    }

    @Override
    public void add(int a , int b) {
        int c =  a + b + 600 ;
        System.out.printf("additon"+c);
    }
}
