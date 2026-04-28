package basics;

import java.util.*;
public class Matrix_mul {
    int x,y;
    int a[][];

    public Matrix_mul(int x,int y) {
        this.x=x;
        this.y=y;
        a=new int[x][y];
    }

    void input(int p)  {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter elements of matrix"+p);
        for(int i=0;i<x;i++)  {
            for(int j=0;j<y;j++)  {
                a[i][j]=sc.nextInt();
            }
        }
    }
    void display(int p)  {
        System.out.println("matrix"+p);
        for(int i=0;i<x;i++)  {
            for(int j=0;j<y;j++)  {
                System.out.print("\t"+a[i][j]);
            }
            System.out.println("\n");
        }

    }
    int compare(Matrix_mul ref)  {
        if(y==ref.x)  {
            return 1;
        }
        else  {
            return 0;
        }
    }
    Matrix_mul multiply(Matrix_mul ref)  {
        Matrix_mul ob3 =new Matrix_mul(x,ref.y);

        for(int i=0;i<x;i++)
        {
            for(int j=0;j<ref.y;j++)
            {
                ob3.a[i][j]=0;
                for(int k=0;k<ref.x;k++)
                {
                    ob3.a[i][j]+=a[i][k]*ref.a[k][j];
                }

            }

        }
        return ob3;

    }
    public static void main(String args[])  {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter dimensions of first matrix");
        int x=sc.nextInt();
        int y=sc.nextInt();
        Matrix_mul ob1=new  Matrix_mul(x,y);

        System.out.println("Enter dimensions of second matrix");
        x=sc.nextInt();
        y=sc.nextInt();
        Matrix_mul ob2=new  Matrix_mul(x,y);
        int p=1;
        ob1.input(p);
        ob1.display(p);
        p++;
        ob2.input(p);
        ob2.display(p);
        if(ob1.compare(ob2)==0)  {
            System.out.println("Wrong dimensions");
        }
        else {
            Matrix_mul ob3= ob1.multiply(ob2);
            p=3;
            ob3.display(p);
        }
    }
}

