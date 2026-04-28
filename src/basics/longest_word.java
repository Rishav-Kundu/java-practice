package basics;

import java.util.Scanner;
public class longest_word {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int j=0,x=0;
        String s2=" ";
        System.out.println("Enter a sentence");
        String s=sc.nextLine();
        s=s+" ";
        System.out.println("Longest word:\n");
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                String p = s.substring(x, i);
                if (p.length() > j) {
                    j = p.length();
                    s2 = p;
                }
                x=i+1;
            }
        }
        x=0;
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                String p = s.substring(x, i);
                if (p.length() == j) {
                   System.out.println(p);
                }
                x=i+1;
            }
        }
       // System.out.println(s2);
    }
}
