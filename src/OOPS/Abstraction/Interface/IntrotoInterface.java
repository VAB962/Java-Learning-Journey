package OOPS.Abstraction.Interface;

interface ai{       //In Interface there not class direct interface
    void lock ();           //In interface the method is default abstract
}


public class IntrotoInterface implements ai {       // if we want to called interface name then
                                                    // we need to use implements keyword

    public void lock(){                          // Must use public because interface method is public
        System.out.printf("Implemented method");    // implementation of method is must
    }
}
