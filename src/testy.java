class A {
    void show() {
        System.out.println("A");
    }
}

class B extends A {
    void show() {
        System.out.println("Display");
    }
}

public class testy {
    public static void main(String[] args) {
        A obj = new B();
        obj.show();
    }
}