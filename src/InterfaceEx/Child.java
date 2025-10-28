package InterfaceEx;

interface Shape{

    int a=100;
    void circle();  //abstrct method only sig

    default boolean rectangle(){
        return true;
    }

    static boolean square(){
        return false;
    }


}

public class Child implements Shape {

    public void circle() {
        System.out.println("Inside child class");
    }

    public static void main(String[] args) {
        Shape sh = new Child();
        sh.circle();
        boolean rec=sh.rectangle();
        boolean sq=  Shape.square();
        System.out.println(rec);
        System.out.println(sq);
        int a1 = Shape.a;
        System.out.println(a1);

    }
}
