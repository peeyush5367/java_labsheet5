class Person {
    Person(String name) {
        System.out.println("Person: " + name);
    }
}

class Student extends Person {
    Student(String name, int id) {
        super(name);
        System.out.println("Student ID: " + id);
    }

    public static void main(String[] args) {
        Student s = new Student("Peeyush", 101);
    }
}
