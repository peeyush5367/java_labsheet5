class A {
    private int privateVar = 10;
    protected int protectedVar = 20;
    public int publicVar = 30;
}

class B extends A {
    public static void main(String[] args) {
        B obj = new B();
        // System.out.println(obj.privateVar); // ❌ Not accessible
        System.out.println(obj.protectedVar);
        System.out.println(obj.publicVar);
    }
}
