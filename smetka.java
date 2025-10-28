package smetka;
import java.util.Scanner;
public class smetka {
	public static void main(String[] args) {
        double smetka = 0;
        System.out.println("Vnesi sto si pazaruval vo kilogrami: ");
        
        Scanner tastatura = new Scanner(System.in);
        
        System.out.println("Jabolki: ");
        double jabolki = tastatura.nextDouble();
        
        System.out.println("Krushi: ");
        double krusi = tastatura.nextDouble();
        
        System.out.println("Grozje: ");
        double grozje = tastatura.nextDouble();
        
        smetka = jabolki*50 + krusi*60 + grozje*100;
        System.out.println("Smetkata iznesuva: " + smetka + "den");
    }
}
