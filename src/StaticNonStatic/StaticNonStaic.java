package StaticNonStatic;

class Static {
     int a = 100;

    public static class Child extends Static {
        void m1() {
            System.out.println(a);
        }
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.m1();
    }
}

