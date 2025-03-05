package MainEcap;

import Encap.Encapsulation;

public class MainEnCap {
    public static void main(String[] s) {
        Encapsulation agelimit=new Encapsulation();
        agelimit.setAge(32);
        agelimit.setName("Java");

        System.out.println(agelimit.getName());
        System.out.println(agelimit.getAge());
       agelimit.returnAgeCondition(32);


    }
}
