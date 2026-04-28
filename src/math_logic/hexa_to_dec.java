package math_logic;

import java.util.Scanner;
public class hexa_to_dec {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double p,t=0;
        System.out.println("Enter hexadecimal string");
        String s = sc.nextLine().toUpperCase();

        // Check for valid entry
        boolean flag=true;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!((ch>='A' && ch<='F')|| (ch>='0' && ch<='9'))){
                flag=false;
                break;
            }
        }
        if(flag) {
            // If valid input, convert to decimal
            for (int i = s.length() - 1; i >= 0; i--) {
                char ch = s.charAt(s.length() - 1 - i);
                if (ch >= '0' && ch <= '9') {
                    p = (double) ch - 48;
                }
                else
                    p=(ch-55);

                t += (p * Math.pow(16, i));
            }
            System.out.println("Decimal=\t" + t);
        }
        else{
            System.out.println("Invalid hexadecimal number");
        }
    }
}
