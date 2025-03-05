package InheritanceEx;

public class Parent {
    double add(double a){
        return a+a;
    }
    double addTwo(double a, double b){
        return a+b;
    }
    public static class Child extends Parent{

        double add(double a){//overriding
            return a+a+a;
        }
        double addTwo(Double a){//Ovrelaoded
            return a*a;
        }

    }

    public static void main(String[] args) {
        Child obj= new Child();
        double addride=obj.add(20.0);
        System.out.println(addride+"Method override");
        double addoverload= obj.addTwo(10, 20);
        System.out.println(addoverload+"Method overloaded");
        double addoverload1=obj.addTwo(30.0);
        System.out.println(addoverload1+"Method overloaded1");

    }
    
}
