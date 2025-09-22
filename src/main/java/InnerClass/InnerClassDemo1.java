package InnerClass;

class Outer1 {
    private String message = "Hello from Outer1";

    class Inner {
        void showMessage() {
            System.out.println("Message: " + message);
        }
    }
}

public class InnerClassDemo1 {
    public static void main(String[] args) {
        Outer1 outer = new Outer1();
        Outer1.Inner inner = outer.new Inner();
        inner.showMessage();
    }
}
