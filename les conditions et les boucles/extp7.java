
import java.util.Scanner;
import javax.security.sasl.SaslServer;

public class extp7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Entrez un entier non nul : ");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Le nombre " + n + " est pair.");
        } else  {
            System.out.println("Le nombre " + n + " est impair.");
          if(n==0){
         System.out.println("0 n'est pas pair ou impaire");
          }
        }
    }
}