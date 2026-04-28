package basics;

import java.util.Scanner;
public class WordLine {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.nextLine();
        s=s+" ";
        int x=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == ' '){
                String p = s.substring(x,i);
                System.out.print(p+ " ");
                String s2 ="";
                for(int j=i-1; j>=x; j--) {
                    s2=s2+s.charAt(j);
                }
                System.out.print(s2);
                if(p.compareTo(s2)== 0) {
                    System.out.println(" basics.palindrome");
                }
                    else {
                        System.out.println();
                    }
                x=i+1;
                }
            }
        }

    }

