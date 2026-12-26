// Sort employees by:
// 1. Experience — descending.
// 2. Salary — descending (if experience is equal).
// 3. Name — alphabetical (if both experience and salary are equal).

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

public class Exercise4 {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee(1, "Rahul", 50000, 5),
            new Employee(2, "Amit", 60000, 5),
            new Employee(3, "John", 70000, 3),
            new Employee(4, "Sam", 60000, 5),
            new Employee(5, "David", 70000, 3)
        ));

        Comparator<Employee> comp = new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {

                // Condition 1: Experience descending
                if (e1.experience != e2.experience) {
                    return Integer.compare(e2.experience, e1.experience);
                }

                // Condition 2: Salary descending
                if (e1.salary != e2.salary) {
                    return Integer.compare(e2.salary, e1.salary);
                }

                // Condition 3: Name ascending
                return e1.name.compareTo(e2.name);
            }
        };

        // Sort employees
        employees.sort(comp);

        // Display employees
        for (Employee item : employees) {
            item.display();
        }
    }
}
