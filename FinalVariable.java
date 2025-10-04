class FinalVariable {
    final int value = 100;

    void display() {
        System.out.println("Final value: " + value);
        // value = 200; // ❌ Cannot change final variable
    }

    public static void main(String[] args) {
        FinalVariable f = new FinalVariable();
        f.display();
    }
}
