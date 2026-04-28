package basics;

public class PrimePalin {
    int a[][] = new int[5][4];

    public boolean isPalin(int k) {
        int t, p = 0, x = k;
        while (x != 0) {
            t = x % 10;
            p = 10 * p + t;
            x = x / 10;
        }
        if (p == k)
            return true;
        else
            return false;
    }

    public boolean isPrime(int k) {
        for (int i = 2; i <= k / 2; i++) {
            if (k % i == 0)
                return false;
        }
        return true;
    }

    public void store() {
        int k = 2;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; ) {
                if (isPalin(k) && isPrime(k)) {
                    a[i][j] = k;
                    j++;
                }
                k++;
            }
        }

    }

    public void display() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("\t" + a[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String Args[]) {
        PrimePalin obj = new PrimePalin();
        obj.store();
        obj.display();
    }
}
