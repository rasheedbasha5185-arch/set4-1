package InnerClass;

class Outer3 {
    class Inner {
        void display() {
            System.out.println("Inner class inside Outer3");
        }
    }

    Inner getInnerObject() {
        return new Inner();
    }
}

public class InnerClassDemo3 {
    public static void main(String[] args) {
        Outer3 outer = new Outer3();
        Outer3.Inner inner = outer.getInnerObject();
        inner.display();
    }
}
