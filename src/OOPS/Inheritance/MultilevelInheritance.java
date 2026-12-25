package OOPS.Inheritance;

class grandfather{
    void gp(){
        System.out.println("method of Grand father");
    }
}

class father extends grandfather{
    void f(){
        System.out.println("method of Father");
    }
}

class son extends father{
    void s(){
        System.out.println("method of Son");
    }
}

class grandson extends son{
    void gs(){
        System.out.println("method of Grand son");
    }
}


public class MultilevelInheritance {

    public static void main (String[] args){

        grandson obj = new grandson();

        obj.gp();
        obj.f();
        obj.s();
        obj.gs();
    }
}
