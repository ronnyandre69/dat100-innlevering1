import java.util.Scanner;

public class skatt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Skriv inn din bruttolønn: ");
        double BruttoLonn = input.nextDouble();
        double skatt = 0;
        
       if (BruttoLonn > 217400) {
           double trinnskatt = Math.min(BruttoLonn, 306050) - 217400;
           skatt += trinnskatt * 0.017;
       }
       if (BruttoLonn > 306050) {
           double trinnskatt = Math.min(BruttoLonn, 697150) - 306050;
           skatt += trinnskatt * 0.040;
       }
       if (BruttoLonn > 697150) {
           double trinnskatt = Math.min(BruttoLonn, 942400) - 697150;
           skatt += trinnskatt * 0.137;
       }
       if (BruttoLonn > 942400) {
           double trinnskatt = Math.min(BruttoLonn, 1410750) - 942400;
           skatt += trinnskatt * 0.167;
       }
       if (BruttoLonn > 1410750) {
           double trinnskatt = BruttoLonn - 1410750;
           skatt += trinnskatt * 0.177;
       }
       System.out.printf("BruttoLønn for %.0f kr: \nTrinnskatt: %.2f kr%n", BruttoLonn, skatt);
       
       input.close();
    }
}

