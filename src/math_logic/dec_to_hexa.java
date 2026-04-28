package math_logic;

import java.util.Scanner;

public class dec_to_hexa {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. in decimal");
        int d=sc.nextInt();
        String s="";
        int q=d;
        int r;
        while(q>0) {
            r=q%16;
            if(r>=10 && r<=15) {
                char t=(char) (r+55);
                s=t + s;
            }
            else {
                s = r + s;
            }
            q=q/16;
        }
//        if(q>=10 && q<=15) {
//            char t=(char) (q+55);
//            s=t + s;
//        }
//        else {
//            s = q + s;
//        }
        System.out.println(s);
    }
}
