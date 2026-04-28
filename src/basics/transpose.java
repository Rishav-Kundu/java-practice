package basics;

import java.util.Scanner;
public class transpose {
    int [][]a;
    int n;
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of matrix");
        n=sc.nextInt();
        a=new int[n][n];
        System.out.println("Enter the value in the array ");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
                a[i][j]=sc.nextInt();
        }
    }
    public void interchange(){
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int t= a[i][j];
                a[i][j]=a[j][i];
                a[j][i]=t;
            }
        }
    }
    public void display(){
        System.out.println("Transpose array:\n");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
       transpose obj=new transpose();
       obj.input();
       obj.interchange();
       obj.display();
    }
}

