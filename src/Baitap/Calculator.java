package Baitap;

public class Calculator {
    public static int counter = 0;
    public static int calculator (int a, int b){
        counter++;
        return a+b;
    }
    public static int calculator (int a, int b, int c){
        counter++;
        return a+b+c;
    }
    public static double calculator (double a, double b){
        counter++;
        return a+b;
    }
}
