class Parent2 {
    void greet() {
        System.out.println("Hello from Parent");
    }
}

class Child2 extends Parent2 {
    void greet() {
        System.out.println("Hello from Child");
    }

    public static void main(String[] args) {
        Parent2 p = new Parent2();
        p.greet();

        Parent2 c = new Child2();
        c.greet();
    }
}
