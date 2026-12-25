package OOPS.Abstraction;

//Rule 5:- If concrete or non-abstract class extends abstraction class ,
// then it is mandatory for that class to provide method implementation of abstract method pf super class

abstract class full{        // If one abstraction class
    abstract void done();   // one method created
}

public class AbstarctionRule5 extends full {                 //extends the parent abstract class using
                                                            // concrete class or non abstract class

    //@Override
    void done() {                   // for abstract the parent from non abstract class need implementation of method
        System.out.printf("need implementation");
    }
}
