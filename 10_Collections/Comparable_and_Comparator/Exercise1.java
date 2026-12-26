// Exercise 1 – Sort Employees by ID using Comparable.
import java.util.*;
class Employee implements Comparable<Employee> {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // TODO 1: Override compareTo()
    @Override
    public int compareTo(Employee other) {
        // Compare employees based on ID (ascending)
        return Integer.compare(this.id, other.id);

        // Works for normal IDs, but subtraction can overflow
        // return (this.id-other.id);  
    }

    // TODO 2: Display employee details
    void display() {
        System.out.println("ID => "+id+", Name => "+name+", Salary => Rs "+salary+"/-");
    }
}

public class Exercise1 {

    public static void main(String[] args) {

        // TODO 3: Create an ArrayList of Employees and Add the following employees
        ArrayList<Employee> emp_list=new ArrayList<>(
            Arrays.asList(
                new Employee(3, "Rahul", 50000),
                new Employee(1, "Amit", 30000),
                new Employee(4, "John", 60000),
                new Employee(2, "Sam", 40000)
            )
        );     

        // TODO 4: Sort the ArrayList
        Collections.sort(emp_list);

        // TODO 5: Print employee details
        for (Employee item : emp_list) {
            item.display();
        }
    }
}
