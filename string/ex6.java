
import java.util.Scanner;

public class ex6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String verbe;
        
        do {
            System.out.print("Donner un verbe du premier groupe (terminé par 'er') : ");
            verbe = sc.nextLine();
        } while (!verbe.endsWith("er") || verbe.length() <= 2);

        String racine = verbe.substring(0, verbe.length() - 2);
        System.out.println("je " + racine + "e");
        System.out.println("tu " + racine + "es");
        System.out.println("il/elle " + racine + "e");
        System.out.println("nous " + racine + "ons");
        System.out.println("vous " + racine + "ez");
        System.out.println("ils/elles " + racine + "ent");
    }
}
