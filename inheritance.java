// 2. Create a program with Parent class as Person and 2 child class Student,Employee. The Person class should have method Studying(), Working(). Inherit the child classes as per the appropriate methods.
// Parent Class – Person
   class Person {

    void studying() {
        System.out.println("Person is studying");
    }

    void working() {
        System.out.println("Person is working");
    }
}

// Child Class – Student
   class Student extends Person {

    @Override
    void studying() {
        System.out.println("Student is studying");
    }
}

// Child Class – Employee
   class Employee extends Person {

    @Override
    void working() {
        System.out.println("Employee is working");
    }
}

// Main Class
  public class Main {

    public static void main(String[] args) {

        Student s = new Student();
        s.studying();

        Employee e = new Employee();
        e.working();
    }
}

/* Output : Student is studying
            Employee is working */


