// Write a program to sort the list of employees based on experience, salary and name using Comparator and lambda expression. Sort the employees in descending order of experience, then in descending order of salary and then in ascending order of name.

import java.util.*;

class Employee {

    int id;
    String name;
    int salary;
    int experience;

    Employee(int id, String name, int salary, int experience) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.experience = experience;
    }

    void display() {
        System.out.println(
            id + " | " + name + " | Salary: " + salary +
            " | Experience: " + experience
        );
    }
}

public class Exercise5 {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee(1, "Rahul", 50000, 5),
            new Employee(2, "Amit", 60000, 5),
            new Employee(3, "John", 70000, 3),
            new Employee(4, "Sam", 60000, 5),
            new Employee(5, "David", 70000, 3)
        ));

        employees.sort(
            Comparator.comparing((Employee e)-> e.experience).reversed()
                .thenComparing(Comparator.comparing((Employee e)->e.salary).reversed())
                .thenComparing((Employee e)->e.name)
        );
        
        for(Employee item:employees){
            item.display();
        }
    }
}
