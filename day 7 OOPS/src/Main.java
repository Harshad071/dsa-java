// --> package
package demo;

// --> interface
interface Printable {
    void print(); // --> abstraction (via interface)
}

// --> abstraction (abstract class)
abstract class Person {
    protected String name; // --> access modifier (protected)

    // --> abstract method
    abstract void role();
}

// --> inheritance (single inheritance)
class Student extends Person implements Printable {
    // --> encapsulation (private data members)
    private int age;

    // --> static keyword
    static String college = "ABC University";

    // --> final keyword
    final int MAX_MARKS = 100;

    // --> constructor (default constructor)
    Student() {
        // --> this keyword
        this.age = 18;
    }

    // --> constructor (parameterized constructor)
    Student(String name, int age) {
        // --> super keyword
        super.name = name;
        this.age = age;
    }

    // --> getters
    public int getAge() {
        return age;
    }

    // --> setters
    public void setAge(int age) {
        this.age = age;
    }

    // --> method overriding (runtime polymorphism)
    @Override
    void role() {
        System.out.println("Role: Student");
    }

    // --> interface implementation
    public void print() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // --> static method
    static void showCollege() {
        System.out.println(college);
    }
}

// --> inheritance (multilevel inheritance)
class EngineeringStudent extends Student {

    EngineeringStudent(String name, int age) {
        super(name, age); // --> super keyword
    }

    // --> method overriding
    @Override
    void role() {
        System.out.println("Role: Engineering Student");
    }
}

public class Main {
    public static void main(String[] args) {

        // --> object creation
        Student s1 = new Student("Harshad", 21);

        // --> polymorphism (parent reference, child object)
        Person p = new EngineeringStudent("Amit", 22);

        s1.print();
        s1.role();

        p.role(); // --> runtime polymorphism

        // --> static access
        Student.showCollege();

        // --> setter
        s1.setAge(23);

        // --> getter
        System.out.println(s1.getAge());
    }
}

/*
--> types of constructor:
    - default constructor
    - parameterized constructor

--> types of inheritance:
    - single inheritance
    - multilevel inheritance
    - multiple inheritance (via interface)
*/

