import java.math.BigInteger;
import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Skriv inn eit heiltal n > 0: ");
        int n = sc.nextInt();
        
        if (n <= 0) {
            System.out.println("Feil; n må være > 0");
            return;
        }
    
    BigInteger fakt = BigInteger.ONE;
    for (int i = 2; i <= n; i++) {
        fakt = fakt.multiply(BigInteger.valueOf(i));
    }
    System.out.println(n + "! = " + fakt);
    }
}