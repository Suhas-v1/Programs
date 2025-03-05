package Pratice;

public class CalFor {
    public static void main(String[] args) {

        int steps = 3497;
        int weight = 40;
        int height = 85;

        double r=(height* 0.413);
        int dis=(int) (1.0f * (r * steps) / 100);


        double v = 0.9f * ((steps * weight / (160934.0 / (height * 0.413))));
        System.out.println(v);
        System.out.println(dis);

    }
}
