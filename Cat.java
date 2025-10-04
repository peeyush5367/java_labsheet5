class Animal2 {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Cat extends Animal2 {
    void eat() {
        System.out.println("Cat eats fish");
    }

    public static void main(String[] args) {
        Animal2 a = new Animal2();
        a.eat();

        Cat c = new Cat();
        c.eat();
    }
}
