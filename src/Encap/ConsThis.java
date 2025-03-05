package Encap;

public class ConsThis {

    int a, b;
    public ConsThis(){
        this(10);
        System.out.println("Inside default cons");
    }
    public ConsThis(int x){
        a=x;
        System.out.println(a);
    }
}
