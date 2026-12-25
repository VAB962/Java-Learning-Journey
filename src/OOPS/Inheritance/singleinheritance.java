package OOPS.Inheritance;

class fathers {

    void father(){
        System.out.println("I amyour father and you are my son");
    }
}

public class singleinheritance extends fathers {

    void son (){

        System.out.println("Don't worry i am your son");
    }



    public static void main(String[] args){

        singleinheritance obj= new singleinheritance();

        obj.father();
        obj.son();

    }

}