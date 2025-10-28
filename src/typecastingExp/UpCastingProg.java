package typecastingExp;

class Parent {

    int a=100;
    void m1(){
        System.out.println("Inside m1");
    }
}

public class UpCastingProg extends Parent {

    void m2(){
        System.out.println("Inside Child class");
    }

    public static void main(String[] args) {

        //UpCastingProg obj=new UpCastingProg();
       // Parent obj1= new UpCastingProg(); //Upcasting

        UpCastingProg obj2=(UpCastingProg) new Parent(); //down casting
        System.out.println(obj2.a);
        obj2.m1();
       // obj1.m2(); //Cannot be access as we created the referance of parent class of object Child class


        obj2.m2(); //
    }
}
