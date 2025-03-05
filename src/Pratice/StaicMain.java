package Pratice;

import staticnonstaic.ExStatic;

public class StaicMain {
    public static void main(String[] args) {
        System.out.println(ExStatic.s);
        String ss=ExStatic.s;
        int len=ss.length();
        System.out.println(len);
    }
}
