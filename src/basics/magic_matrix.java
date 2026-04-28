package basics;

import java.util.*;
public class magic_matrix {
   public static void main(String args[])
   {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter size of matrix");
       int n=sc.nextInt();
       int a[][]= new int[n][n];
       int i,j,p=0,t=1,x,k,l=0;
       System.out.println("Enter elements of matrix");
       for( i=0;i<n;i++)
       {
           for( j=0;j<n;j++)
           {
               a[i][j]=sc.nextInt();
           }
       }
        for(i=0;i<n;i++)
        {
            p +=a[i][0];
        }
      while(t==1) {
          for (i = 0; i < n; i++) {
              x = 0;
              for (j = 0; j < n; j++) {
                  x += a[i][j];
              }
              if (x != p) {
                  t = 0;
                  l = 1;
                  break;
              }
          }

          for (j = 0; j < n; j++) {
              x = 0;
              for (i = 0; i < n; i++) {
                  x += a[i][j];
              }
              if (x != p) {
                  t = 0;
                  l = 1;
                  break;
              }
          }

          x = 0;
          for (i = 0; i < n; i++) {
              for (j = 0; j < n; j++) {
                  if (i == j) {
                      x += a[i][j];
                  }
              }
          }
          if (x != p) {
              t = 0;
              l = 1;
              break;
          }
          i=0;
          j=n-1;
          x=0;
          while(i!=n && j>=0)
          {
              x+=a[i][j];
              j--;
              i++;
          }
          if (x != p) {
              t = 0;
              l = 1;
              break;
          }
          t=0;
      }
      if(l==1) {
       System.out.println(" Not magic matrix");
      }
      else {
          System.out.println("magic matrix");
      }



   }
}
