package basics;

import java.util.Scanner;

public class MagicMatrix {
    int ar[][];
    int size;

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the matrix ");
        size = sc.nextInt();
        ar=new int[size][size];

        System.out.println("Enter numbers into the array ");
        for(int i=0;i<size;i++)
            for(int j=0;j<size;j++)
                ar[i][j]=sc.nextInt();
    }

    public void check(){
        int sum=0;
        int x=0,y=0,d1=0,d2=0;
        boolean flag=true;
        // Assign first row basics.sum
        for(int i=0;i<size;i++)
            sum+=ar[0][i];

        for(int i=0;i<size;i++){
            x=0;y=0;
            for(int j=0;j<size;j++){
                x+=ar[i][j];
                y+=ar[j][i];
            }
            if(x!=sum || y!=sum){
                flag=false;
                break;
            }
            d1=d1+ar[i][i];
            d2=d2+ar[i][size-i-1];
        }
        if(flag && sum == d1 && sum ==d2)
            System.out.println("Magic Matrix");
        else
            System.out.println("Not Magic matrix");
    }

    public static void main(String[] args) {
        MagicMatrix obj = new MagicMatrix();
        obj.input();
        obj.check();
    }

}
