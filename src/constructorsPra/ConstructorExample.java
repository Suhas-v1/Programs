package constructorsPra;

public class ConstructorExample {
    int empid;
    String name;
    double sal;
    float tag;
    char ch;

    ConstructorExample(int id, String s) {
        empid=id;
         name=s;
    }

    ConstructorExample(){
        empid=0;
    }

    void printEmpDetails() {
        System.out.println(empid + " " + name + " " +sal+" "+tag+" "+ch+" ");
    }

    public static void main(String[] args) {
       // ConstructorExample cons = new ConstructorExample(12, "Suhas");
        ConstructorExample cons1=new ConstructorExample();
        cons1.printEmpDetails();

    }
}
