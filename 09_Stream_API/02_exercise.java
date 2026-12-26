public class 02_exercise {

    // Filter even numbers and print them.
        nums1.stream()
            .filter(x->x%2==0)
            .forEach(x -> System.out.println(x));

    // 1. Filter numbers greater than 10.
    // 2. Multiply each number by 2.
    // 3. Collect results into a new List.
        List<Integer> result2 = nums2.stream()
            .filter(x -> x > 10)
            .map(x->(x*2))
            .collect(Collectors.toList()); 

    // 1. Remove duplicates.
    // 2. Sort in ascending order.
    // 3. Collect into a new List.
        List<Integer> result3 = nums3.stream()
            .distinct()
            .sorted()
            .collect(Collectors.toList());

    // 1. Convert nested lists into one flat stream.
    // 2. Collect all elements into one List.
        List<Integer> result4 = nums4.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());


    List<Employee> employees = Arrays.asList(
            new Employee(1, "Rahul", 50000),
            new Employee(2, "Amit", 30000),
            new Employee(3, "John", 60000),
            new Employee(4, "Sam", 40000),
            new Employee(5, "David", 45000)
        );

    // 1. Filter employees with salary > 40000.
    // 2. Extract employee names.
    // 3. Sort names alphabetically.
    // 4. Collect names into a new List.
        List<String> result5 = employees.stream()
            .filter(emp -> emp.salary > 40000)
            .map(emp -> emp.name)
            .sorted()
            .collect(Collectors.toList());
}
