package OOPS.Constructor;

public class superparent {

    superparent(){

        System.out.println("Parent Constructor Called");
    }

    static class child extends superparent{

        child(){
            super();
            System.out.println("Child Constructor Called");
        }
    }

    public static void main(String[] args) {
        child s1 = new child();

    }
}

