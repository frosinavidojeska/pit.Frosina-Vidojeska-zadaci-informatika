package najgolembroj;
import java.util.Scanner;
public class najgolem_broj {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Najgolem od N vcitani broevi.");
        
        int n, x, max = -0;
        System.out.print("Kolku broevi ke proveruvas: ");
        n = input.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Vnesi go " + i + ". broj: ");
            x = input.nextInt();
            
            if (x > max) {
                max = x;
            }
        }
        
        System.out.println("Najgolemiot broj e " + max);
    }


}
