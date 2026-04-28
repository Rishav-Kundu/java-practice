package basics;

import java.util.Scanner;
public class box {
    int l,b,h;
    void input() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length, breadth and height");
        l=sc.nextInt();
        b=sc.nextInt();
        h=sc.nextInt();
    }
    void calculate(int a, int b) {
        System.out.println(a*b);
    }
    void area() {
        System.out.println("The dimensions are");
        calculate(l,b);
        calculate(b,h);
        calculate(h,l);
    }
    public static void main(String Args[]) {
        box ob=new box();
        ob.input();
        ob.area();
    }
}
