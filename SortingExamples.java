import java.util.*;

class Student {
    private String name;
    private int marks;
    private String grade;

    public Student(String name, int marks, String grade) {
        this.name = name;
        this.marks = marks;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getMarks() { return marks; }
    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return name + " - Marks: " + marks + ", Grade: " + grade;
    }
}

class Person {
    private String firstName;
    private String lastName;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}

class Car {
    private String brand;
    private String model;
    private int year;

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public int getYear() { return year; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + ")";
    }
}

class Book {
    private String title;
    private double price;
    private String author;

    public Book(String title, double price, String author) {
        this.title = title;
        this.price = price;
        this.author = author;
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return title + " by " + author + " - $" + price;
    }
}

public class SortingExamples {
    public static void main(String[] args) {
        // 1. Sort Students
        List<Student> students = Arrays.asList(
            new Student("Alice", 85, "B"),
            new Student("Bob", 92, "A"),
            new Student("Charlie", 85, "B"),
            new Student("David", 78, "C")
        );

        Collections.sort(students, (s1, s2) -> {
            if (s2.getMarks() != s1.getMarks()) {
                return Integer.compare(s2.getMarks(), s1.getMarks());
            }
            return s1.getName().compareTo(s2.getName());
        });

        System.out.println("Sorted Students:");
        students.forEach(System.out::println);
        System.out.println();

        // 2. Sort Persons
        List<Person> persons = Arrays.asList(
            new Person("John", "Doe"),
            new Person("Alice", "Smith"),
            new Person("Bob", "Doe"),
            new Person("Charlie", "Brown")
        );

        Collections.sort(persons, (p1, p2) -> {
            int lastNameCompare = p1.getLastName().compareTo(p2.getLastName());
            if (lastNameCompare != 0) return lastNameCompare;
            return p1.getFirstName().compareTo(p2.getFirstName());
        });

        System.out.println("Sorted Persons:");
        persons.forEach(System.out::println);
        System.out.println();

        // 3. Sort Cars
        List<Car> cars = Arrays.asList(
            new Car("Toyota", "Camry", 2020),
            new Car("Honda", "Civic", 2022),
            new Car("Ford", "Focus", 2018)
        );

        Collections.sort(cars, (c1, c2) -> Integer.compare(c2.getYear(), c1.getYear()));

        System.out.println("Sorted Cars:");
        cars.forEach(System.out::println);
        System.out.println();

        // 4. Sort Books
        List<Book> books = Arrays.asList(
            new Book("Java Basics", 29.99, "John Smith"),
            new Book("Advanced Java", 39.99, "Alice Brown"),
            new Book("Spring Framework", 29.99, "John Smith"),
            new Book("Data Structures", 19.99, "Alice Brown")
        );

        Collections.sort(books, (b1, b2) -> {
            int priceCompare = Double.compare(b1.getPrice(), b2.getPrice());
            if (priceCompare != 0) return priceCompare;
            int authorCompare = b1.getAuthor().compareTo(b2.getAuthor());
            if (authorCompare != 0) return authorCompare;
            return b2.getTitle().compareTo(b1.getTitle());
        });

        System.out.println("Sorted Books:");
        books.forEach(System.out::println);
    }
}