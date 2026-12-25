package OOPS.Constructor;

public class animalsuper {

    animalsuper(){
        System.out.println("Animal is created");
    }

    static class dog extends animalsuper {

        dog(){
            super();
            System.out.println("Dog is created");
        }
    }

    public static void main(String[] args) {

        dog s1 = new dog();
    }
}
