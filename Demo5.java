package svpp;


class Parent {
    int number = 200;

    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    int number = 300;

    void show() {
        System.out.println(super.number);
    }
}

public class Demo5 {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}