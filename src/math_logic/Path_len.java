package math_logic;

import java.util.*;
public class Path_len {
    int x,y;

    void input(int i) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter co-ordinate "+i);
        x=sc.nextInt();
        y=sc.nextInt();
    }
    double distance(Path_len ref) {
        return Math.sqrt(Math.pow(x-ref.x,2)+Math.pow(y-ref.y,2));
    }
//    public static void main(String args[])  {
//        math_logic.Path_len[] obj= new math_logic.Path_len[5];
//        for(int i=0;i<obj.length;i++){
//            obj[i]=new math_logic.Path_len();
//            obj[i].input();
//        }
//
//        double s=0;
//        for(int i=1;i<obj.length;i++){
//            s=s+obj[i-1].distance(obj[i]);
//        }
//        System.out.println("Total Distance="+s);
//    }

    public static void main(String[] args) {
        Path_len obj1=new Path_len();
        int i=1;
        obj1.input(i);
        double s=0;
        double min=0,max=0;
        for( i=2;i<=5;i++){
            Path_len obj2=new Path_len();
            obj2.input(i);
            double k =obj1.distance(obj2);
            if(i==2) {
                min=k;max=k;
            }
            else {
                if (k < min) {
                     min=k;
                }
                if (k > max) {
                    max=k;
                }
            }
            s+=k;
            obj1=obj2;
        }
        System.out.println("Min Distance = "+min);
        System.out.println("Max Distance = "+max);
        System.out.println("Total Distance = "+s);
    }
}
