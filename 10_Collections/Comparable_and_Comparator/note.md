Imagine we have an ArrayList of integers:

    ArrayList<Integer> numbers = new ArrayList<>();

    numbers.add(40);
    numbers.add(10);
    numbers.add(30);
    numbers.add(20);

    Collections.sort(numbers);

    System.out.println(numbers);

Java already knows how to compare integers.

But what happens when we create our own class?

**Now create a list:**

    ArrayList<Student> students = new ArrayList<>();

    students.add(new Student(3, "Rahul", 23));
    students.add(new Student(1, "Amit", 21));
    students.add(new Student(2, "John", 22));

    Collections.sort(students);    // compilation Error

Java doesn't know whether we want to sort students by:
- ID
- Name
- Age
We need to tell Java how to compare two Student objects.

That's where Comparable and Comparator come in.

## 1. Comparable – Natural ordering
defines the default or natural sorting order of a class.

For example, if we decide that Student objects should naturally be sorted by their ID, we implement Comparable.

Syntax
```java
class Student implements Comparable<Student> {

    int id;
    String name;
    int age;

    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.id, other.id);
    }
}
```

    public int compareTo(Student other)

It compares the current object (this) with another object (other).

Understanding compareTo()

    Suppose:
    Student s1 = new Student(3, "Rahul", 23);
    Student s2 = new Student(1, "Amit", 21);

    Now s1.compareTo(s2);
    Internally Integer.compare(3, 1);

Result
|Return value	|Meaning|
|---------------|--------|
|Negative	|this comes before other|
|Zero	|Both are equal in sorting order|
|Positive	|this comes after other|

**Note: Comparable is implemented inside the class itself.**

## 2. Comparator – Custom ordering
Now imagine we have already implemented Comparable to sort students by ID.

But sometimes we want to sort by age, name, or some other property.

That's what Comparator solves.

Comparator allows we to define different sorting rules externally, without modifying the original class.

Syntax
```java
Comparator<Student> sortByAge = new Comparator<Student>() {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.age, s2.age);
    }
};

// Now sort:
students.sort(sortByAge);
```

**Modern Comparator syntax (Lambda)**

Instead of writing the entire anonymous class:

    Comparator<Student> sortByAge = (s1, s2) -> Integer.compare(s1.age, s2.age);

    // or directly
    students.sort((s1, s2) -> Integer.compare(s1.age, s2.age));

## 2.1 Comparator with multiple conditions

Suppose we have:
|Student	|Age	|Marks|
|----------|--------|-----|
|Amit	|21	|80|
|Rahul	|22	|90|
|John	|21	|95|
|Sam	|22	|70|

requirement:
1. Sort by age in ascending order.
2. If age is the same, sort by marks in descending order.

Approch:

```java
Comparator<Student> customSort = (s1, s2) -> {
    // First compare ages.
    if (s1.age != s2.age) {
        return Integer.compare(s1.age, s2.age);
    }

    // If ages are equal, compare marks:
    return Integer.compare(s2.marks, s1.marks);
}
```

can also write this using `Comparator chaining`:

    Comparator<Student> customSort =
            Comparator.comparingInt((Student s) -> s.age)
                    .thenComparing(
                        Comparator.comparingInt(
                            (Student s) -> s.marks
                        ).reversed()
                    );

Important methods to know

| Method | Purpose |
| --- | --- |
| `compareTo()` | Compare objects using Comparable |
| `compare()` | Compare objects using Comparator |
| `Collections.sort(list)` | Sort using natural ordering |
| `list.sort(comparator)` | Sort using custom ordering |
| `Comparator.comparing()` | Sort using a property |
| `thenComparing()` | Add a secondary sorting condition |
| `reversed()` | Reverse sorting order |
| `Comparator.comparingInt()` | Compare integer properties |

**Note**

`TreeSet` and `TreeMap` use comparison results to determine ordering and uniqueness.

If a Comparator returns 0 for two objects, TreeSet treats them as equivalent for set storage, even if their IDs or other fields differ. This is an important interview topic.