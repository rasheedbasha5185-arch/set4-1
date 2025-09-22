package InnerClass;

class Outer4 {
    class Inner {
        void printIndex(int i) {
            System.out.println("Inner object at index: " + i);
        }
    }
}

public class InnerClassDemo4 {
    public static void main(String[] args) {
        Outer4 outer = new Outer4();
        for (int i = 1; i <= 3; i++) {
            Outer4.Inner inner = outer.new Inner();
            inner.printIndex(i);
        }
    }
}
