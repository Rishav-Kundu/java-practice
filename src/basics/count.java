package basics;

import java.util.Scanner;

public class count {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.nextLine();
        s=" "+s;
        int k=0,i;
        for(i=0;i<s.length()-1;i++) {
            if(s.charAt(i)==' ' && s.charAt(i+1)!=' ')
                k++;
            }
        System.out.println(k);
    }
}