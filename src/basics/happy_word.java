package basics;

import java.util.*;
public class happy_word {
    private static Math math;

    public static void main(String Args[]) {
        Scanner sc = new Scanner(System.in);
        String s1 = " ", s2 = " ";
        int i;
        double d = 0;
        System.out.println("Enter a string in caps");
        String s = sc.nextLine();
        for (i = 0; i < s.length(); i++) {
            s1 = s1 + Integer.toString((int) s.charAt(i));
        }
        if (s1.length() == 1) {
            if ((int)s1.charAt(0) == 1) {
                System.out.println("Happy word");
            } else {
                System.out.println("Unhappy word");
            }
        }
        else {
            while (true) {
                for (i = 0; i < s1.length(); i++) {
                    d = d + (Math.pow((int) s1.charAt(i), 2));
                }
                s1 = Double.toString(d);
                if (s1.length() == 1) {
                    if (d == 1) {
                        System.out.println("Happy word");
                    } else {
                        System.out.println("Unhappy word");
                    }
                    break;
                }
                d=0;
            }
        }
    }
}