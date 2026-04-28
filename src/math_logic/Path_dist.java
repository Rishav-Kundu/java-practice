package math_logic;

import java.util.*;
public class Path_dist {
    int x,y;

    void input(int i)  {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter co-ordinate "+i);
        x=sc.nextInt();
        y=sc.nextInt();
    }
    double distance(Path_dist ref)
    {
        return Math.sqrt(Math.pow(x-ref.x,2)+Math.pow(y-ref.y,2));
    }
    double minimum(Path_dist ref,double min)  {
        double t=distance(ref);
        if(t<min) {
            return t;
        }
        else {
            return min;
        }
    }
    double maximum(Path_dist ref, double max)  {
        double t=distance(ref);
        if(t>max) {
            return t;
        }
        else {
            return max;
        }
    }
    public static void main(String args[]) {
        Path_dist[] obj = new Path_dist[5];
        for (int i = 0; i < obj.length; i++) {
            obj[i] = new Path_dist();
            obj[i].input(i);
        }

        double s = 0;
        double min=0,max=0;
        for (int i = 0; i < obj.length; i++) {
            for (int j = 0; j < obj.length; j++) {
                if (i == j) {
                    continue;
                } else {
                    double d = obj[i].distance(obj[j]);
                    if (i == 0 && j == 1) {
                        min = max = d;
                    } else {
                        min = obj[i].minimum(obj[j], min);
                        max = obj[i].maximum(obj[j], max);
                    }
                }
            }
        }
            System.out.println("Minimum Distance = "+min);
            System.out.println("Maximum Distance = "+max);
        for(int i=1;i<obj.length;i++){
            s=s+obj[i-1].distance(obj[i]);
        }
            System.out.println("Total Distance=" + s);

    }
}
