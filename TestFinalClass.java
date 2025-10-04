final class FinalClass {
    void display() {
        System.out.println("Inside final class");
    }
}


class TestFinalClass {
    public static void main(String[] args) {
        FinalClass f = new FinalClass();
        f.display();
    }
}
