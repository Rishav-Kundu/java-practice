package basics;

import java.util.*;

class Spiral
{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int r, c;
        System.out.println("Enter no. of rows ");
        r = sc.nextInt();
        System.out.println("Enter no. of columns ");
        c = sc.nextInt();
        int A[][] = new int[r][c];
        int r1 = 0, c1 = 0, r2 = r - 1, c2 = c - 1, i, n = 1, m = r * c;

        while (n <= m) {

            for (i = c1; i <= c2 && n <= m; i++) {
                A[r1][i] = n++;
            }
            r1++;


            for (i = r1; i <= r2 && n <= m; i++) {
                A[i][c2] = n++;
            }
            c2--;
            for (i = c2; i >= c1 && n <= m; i--) {
                A[r2][i] = n++;
            }
            r2--;

        for (i = r2; i >= r1 && n <= m; i--) {
            A[i][c1] = n++;
        }
        c1++;
    }
        for(i=0;i<r; i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(A[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
