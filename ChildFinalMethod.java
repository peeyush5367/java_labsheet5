class Parent {
    final void show() {
        System.out.println("Final method in Parent");
    }
}

class ChildFinalMethod extends Parent {
   

    public static void main(String[] args) {
        ChildFinalMethod c = new ChildFinalMethod();
        c.show();
    }
}
