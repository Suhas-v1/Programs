package InheritanceEx;

public class InheritancePg {

    int a=100;
    void m1(){
        System.out.println(a);
    }

    static class Child extends InheritancePg{
        int b=200;
        void m2(){
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        Child obj= new Child();
        obj.m1();
        obj.m2();
    }
}
