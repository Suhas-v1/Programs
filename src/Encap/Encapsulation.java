package Encap;

public class Encapsulation {

    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;

    }

    public int getAge() {

        return age;
    }

   public void returnAgeCondition(int age){
        this.age=age;
        if (age<=22){
            System.out.println("Wrong Age");
        }else {
            System.out.println("Right Age");
        }
   }

}
