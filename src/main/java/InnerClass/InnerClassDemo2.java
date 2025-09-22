package InnerClass;

class Outer2 {
    class Inner {
        private String name;
        Inner(String name) {
            this.name = name;
        }
        void greet() {
            System.out.println("Hello, " + name);
        }
    }
}

public class InnerClassDemo2 {
    public static void main(String[] args) {
        Outer2 outer = new Outer2();
        Outer2.Inner inner = outer.new Inner("Rasheed");
        inner.greet();
    }
}
