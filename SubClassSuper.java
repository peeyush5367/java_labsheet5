class SuperClass {
    void display() {
        System.out.println("Display from SuperClass");
    }
}

class SubClassSuper extends SuperClass {
    void display() {
        System.out.println("Display from SubClassSuper");
    }

    void showBoth() {
        super.display(); // Super class
        display();       // Sub class
    }

    public static void main(String[] args) {
        SubClassSuper s = new SubClassSuper();
        s.showBoth();
    }
}
