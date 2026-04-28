package basics;

import java.util.*;

class arrayprime{

    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int i,j,sum=0;
        int a[]= new int[10];
        System.out.println("Enter 10 nos.");
        for(i=0;i<10;i++)
        {
            a[i]=sc.nextInt();
        }
        for(i=0;i<10;i++)
        {
            if(a[i]==1)
                continue;
            int f=0;
            for(j=2;j<=a[i]/2;j++)
            {
                if(a[i]%j==0)
                {
                    f=1;
                    break;
                }
            }

            if(f==0)
            {
                sum+=a[i];
            }
        }
        System.out.println("Sum of all the basics.prime nos. ="+sum);
    }
}
