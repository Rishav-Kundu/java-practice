package basics;

import java.util.Scanner;

public class max_vowel {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.nextLine();
        String s1=" ",s2="";
        s=" "+s+" ";
        int p=0,k=0,vowel=0;
        int i,j;
        for(i=0;i<s.length()-1;i++) {
            if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') {
                k++;
                j = i + 1;
                while (s.charAt(j) != ' ') {
                    j++;
                }
                for (int t = i + 1; t < j; t++) {
                    s1 = s1 + s.charAt(t);
                    if (s.charAt(t) == 'a' || s.charAt(t) == 'e' || s.charAt(t) == 'i' || s.charAt(t) == 'o' || s.charAt(t) == 'u') {
                        p++;
                    }
                }
                if (p >= vowel) {
                    vowel = p;
                    s2="";
                    s2 = s1;
                }
                s1="";
            }
        }
        System.out.println("Total no. of words="+k);
        System.out.println("word with most vowels=\t"+s2);
    }
}