package AccessModifiers;

public class Accessmodifiers {

    //what ever private we cannot access it outside the class

    private int age = 23;
    int salary ;
    public double auu ;
    protected String lo ;

    void test (){
        System.out.println("this method is having defult access modifire");
    }

    public void abc (){
        System.out.println("this method is having public  access modifire");
    }

    private void eert (){
        System.out.println("this method is having private access modifire");
    }

    protected void tests (){
        System.out.println("this method is having protected access modifire");
    }
}
