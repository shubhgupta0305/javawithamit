package solutions.Day28;

import java.util.Scanner;
public class Day28q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long base = scanner.nextLong();
        long exponent = scanner.nextLong();
        long modulus = scanner.nextLong();
        long result = 1 % modulus;
        base %= modulus;
        for (long i = 0; i < exponent; i++) {
            result = (result * base) % modulus;
        }
        System.out.println(result);
        scanner.close();
    }
    
}
    
