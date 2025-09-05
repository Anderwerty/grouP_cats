package module1.lesson18;

public class Example4 {
    public static void main(String[] args) {
        B b = new B(1);
        MyClass myClass = new MyClass(b);
        b.setValue(1000);
        B b1 = myClass.getB();
        b1.setValue(1_000_000);
        System.out.println(myClass);

    }
}

class MyClass {
    private final B b;

    public MyClass(B b) {
        this.b = new B(b.getValue());
    }

    public final B getB() {
        return new B(b.getValue());
    }

    public String toString() {
        return "MyClass -> " + b.toString();
    }


}

class B {
    int value;

    public B(int value) {
        this.value = value;
    }

    public void setValue(int value) {

        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public String toString() {
        return "B: " + value;
    }
}
