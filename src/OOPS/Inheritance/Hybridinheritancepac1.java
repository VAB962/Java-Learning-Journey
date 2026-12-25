package OOPS.Inheritance;

class Employee1{
    String name = "Vishal";
    int id = 45 ;
    void displayEmployee(){

    }
}

class  Developer extends Employee1{
    String department = "Computer";
    void showDepartment(){

    }
}

class FrontendDev extends Developer{
    void frontendSkills(){
        System.out.println("HTML, CSS, JavaScript");
    }

}

class ReactDeveloper extends FrontendDev {
    void reactFramework(){
        System.out.println("React.js Developer");
    }
}

class BackendDev extends Developer{
    void backendSkills(){
        System.out.println("Java, SQL, Spring Boot");
    }

}

class JavaDeveloper extends BackendDev{
    void javaFramework(){
        System.out.println("Spring Boot Developer");
    }
}


public class Hybridinheritancepac1 {
    public static void main(String[] args) {
        ReactDeveloper react = new ReactDeveloper();
        JavaDeveloper java = new JavaDeveloper();

        react.showDepartment();
        react.reactFramework();
        react.displayEmployee();
        react.frontendSkills();
        System.out.println("hey"+java.department);
        System.out.println(java.id);
        System.out.println(java.name);

    }
}
