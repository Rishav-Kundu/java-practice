package basics;

public class prime {

    public static void main(String[] args)
    {
        System.out.println("All 3-digit Prime no. are:");
        int f,n=0;
        for(int i=100;i<=999;i++)
        {   f=0;
            for(int j=2; j<i/2; j++)
            {
                if(i%j==0)
                {
                    f=1;
                    break;
                }
            }
            if(n==10)
            {
                System.out.println();
                n=0;
            }
            if(f==0)
            {
                System.out.print(i+"\t");
                n++;
            }

        }
    }
}
