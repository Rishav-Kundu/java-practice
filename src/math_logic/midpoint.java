package math_logic;

import java.util.*;
public class midpoint {
    int x,y;
    void input() {
        Scanner sc=new Scanner(System.in);
        x=sc.nextInt();
        y=sc.nextInt();
    }
    midpoint mid(midpoint ref) {
        midpoint ob3= new midpoint();
        ob3.x=(x+ref.x)/2;
        ob3.y=(y+ref.y)/2;
        return ob3;
    }

    void display() {
        System.out.println("mid math_logic.point = ("+x+","+y+")");
    }
    public static void main(String args[]) {
        midpoint ob1= new midpoint();
        midpoint ob2= new midpoint();
        System.out.println("Enter x,y values of math_logic.point 1");
        ob1.input();
        System.out.println("Enter x,y values of math_logic.point 2");
        ob2.input();
        midpoint ob3=ob1.mid(ob2);
        ob3.display();
    }
}
