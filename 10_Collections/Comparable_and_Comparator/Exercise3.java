// Scenario: We have an Employee list. This time, we need three different sorting orders:
// 1. Salary — ascending.
// 2. Salary — descending.
// 3. Name — alphabetical.
// We don't want to modify the Employee class every time we need a different sorting order.

import java.util.*;

class Employee {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + salary);
    }
}

public class Exercise3 {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee(1, "Rahul", 50000),
            new Employee(2, "Amit", 30000),
            new Employee(3, "John", 60000),
            new Employee(4, "Sam", 40000)
        ));

        // TODO 1: Sort by salary ascending
        employees.sort((e1,e2)-> Integer.compare(e1.salary, e2.salary));
        for(Employee item:employees){
            item.display();
        }
        System.out.println("=====================");
        // TODO 2: Sort by salary descending
    employees.sort((e1,e2)-> Integer.compare(e2.salary, e1.salary));
        for(Employee item:employees){
            item.display();
        }
        System.out.println("=====================");
        // TODO 3: Sort by name alphabetically
        employees.sort((e1,e2)-> e1.name.compareTo(e2.name));
        for(Employee item:employees){
            item.display();
        }
    }
}