package basics;

import java.util.*;

class fillprime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = 1, i, j, k, x, p = 2;
        int a[][] = new int[4][5];

        for (i = 0; i<4; i++) {
            for (j = 0;j<5 ; j++) {
                x=1;
                while (x!= 0) {
                    t=1;
                    for (k = 2; k <= p / 2; k++) {
                        if (p % k == 0)
                            t = 0;
                    }
                    if (t == 1) {
                        a[i][j] = p;
                        x=0;
                    }
                    p++;
                }
            }
        }
        for (i = 0; i < 4; i++) {
            for (j = 0; j < 5; j++) {
                System.out.print("\t"+a[i][j]);
            }
            System.out.println();
        }
    }
}