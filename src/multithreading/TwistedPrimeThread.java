package multithreading;

import java.util.*;

public class TwistedPrimeThread implements Runnable {
    String name;
    Thread t;
    int num;
    static int x = 0;

    TwistedPrimeThread(String threadname, int n) {
        name = threadname;
        num = n;
        t = new Thread(this, name);
        t.start();
    }
    public void run() {
        if(t.getName().equals("two")){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        int i, n = num;
        if (name.equals("one")) {
            for (i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    System.out.println("It is not a twisted Prime");
                    x++;
                    break;
                }
            }
        } else if (name.equals("two") && x == 0) {
            int a, s = 0, n1 = n;
            while (n1 != 0) {
                a = n1 % 10;
                n1 = n1 / 10;
                s = 10 * s + a;
            }
            for (i = 2; i <= s / 2; i++) {
                if (s % i == 0) {
                    System.out.println("It is not a twisted Prime");
                    x++;
                    break;
                }
            }
            if (x == 0)
                System.out.println("It is a twisted Prime");

        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no");
        int num = sc.nextInt();
        TwistedPrimeThread n1 = new TwistedPrimeThread("one", num);
        TwistedPrimeThread n2 = new TwistedPrimeThread("two", num);
    }
}