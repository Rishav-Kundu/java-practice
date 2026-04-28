package OOPs.bankingsystem;


import java.util.Scanner;

public class BankMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount acc = new BankAccount(101, "Rishav", 5000);

        acc.display();

        System.out.print("Enter amount to deposit: ");
        double d = sc.nextDouble();
        acc.deposit(d);

        System.out.print("Enter amount to withdraw: ");
        double w = sc.nextDouble();
        acc.withdraw(w);

        acc.display();

        sc.close();
    }
}