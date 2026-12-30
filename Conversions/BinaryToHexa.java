package Conversions;

import java.util.Scanner;

public class BinaryToHexa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String n = sc.nextLine();
        
        int len = n.length() - 1;
        int decimal = 0;
        int i = 0;

        while (len >= 0) {
            int digit = n.charAt(len) - '0'; 
            decimal += digit * (int) Math.pow(2, i++);
            len--;
        }

        String hex = "";
        if (decimal == 0) {
            hex = "0";
        } else {
            while (decimal > 0) {
                int rem = decimal % 16; 
                if (rem > 9) {
                    switch (rem) {
                        case 10:
                            hex = "A" + hex;
                            break;
                        case 11:
                            hex = "B" + hex;
                            break;
                        case 12:
                            hex = "C" + hex;
                            break;
                        case 13:
                            hex = "D" + hex;
                            break;
                        case 14:
                            hex = "E" + hex;
                            break;
                        case 15:
                            hex = "F" + hex;
                            break;
                    }
                } else {
                    hex = rem + hex;
                }
                decimal /= 16;
            }
        }

        System.out.println("Hexadecimal: " + hex);
        sc.close();
    }
}