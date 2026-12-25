package OOPS.Constructor;

public class employee {

    int id ;
    int salary;

    employee (int id , int salary){
        this.id = id;
        this.salary = salary;
    }
    void display(){
        System.out.println("Id :"+id);

        System.out.println("Salary :"+salary);
    }

    public static void main(String[] args) {
        employee s1 = new employee(101, 25000);
        employee s2 = new employee(102, 35000);

        System.out.println("Employee 1");
        s1.display();

        System.out.println("Employee 2");
        s2.display();
    }
}
