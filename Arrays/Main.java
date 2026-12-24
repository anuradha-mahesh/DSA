interface A {
    default void show() {
        System.out.println("A method");
    }
}

interface B {
    default void show() {
        System.out.println("B method");
    }
}

class C implements A, B {
    @Override
    public void show() {
        System.out.println("C method");
    }
}

public class Main {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}

