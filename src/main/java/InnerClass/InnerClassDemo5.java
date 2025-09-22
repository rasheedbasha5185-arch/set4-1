package InnerClass;

class Outer5 {
    private String company = "VCTI";

    class Inner {
        void showCompany() {
            System.out.println("Working at " + company);
            System.out.println("Outer reference: " + Outer5.this);
        }
    }
}

public class InnerClassDemo5 {
    public static void main(String[] args) {
        Outer5 outer = new Outer5();
        Outer5.Inner inner = outer.new Inner();
        inner.showCompany();
    }
}
