package basics;

import java.util.Scanner;

public class palindrome {


    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        String s2="";
        int i;
        System.out.println("Enter string");
        String s1=sc.nextLine();
        for(i=s1.length()-1; i>=0; i--) {
            s2=s2+s1.charAt(i);
        }
        if(s1.compareTo(s2)== 0) {
            System.out.println("basics.palindrome");
        }
        else {
            System.out.println("not a basics.palindrome");
        }
    }

}
