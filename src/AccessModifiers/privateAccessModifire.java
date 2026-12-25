package AccessModifiers;

public class privateAccessModifire {

    void test(){
        System.out.println("test method is part of class private");
    }

    public static void main (String[] args){
                System.out.println("in any class we can create one main method ");
    }


    class ranje{

        public static void main (String[] args){
            privateAccessModifire obj=new privateAccessModifire();
            obj.test();
        }
    }
}
