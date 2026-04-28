package math_logic;

import java.util.*;
public class point {
    Scanner sc=new Scanner(System.in);
    int x,y;

    void input() {
        x=sc.nextInt();
        y=sc.nextInt();
    }

    double distance(point ref) {
        return Math.sqrt(Math.pow(x-ref.x,2)+Math.pow(y-ref.y,2));
    }

    void display(point ref) {
        System.out.println("Distance=\t"+distance(ref));
    }

    public static void main(String args[]) {
        point ob1=new point();
        point ob2=new point();
        System.out.println("Enter x,y values of math_logic.point 1");
        ob1.input();
        System.out.println("Enter x,y values of math_logic.point 2");
        ob2.input();
        ob1.display(ob2);
    }

}
