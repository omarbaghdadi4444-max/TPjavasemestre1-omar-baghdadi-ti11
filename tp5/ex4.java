import java.util.Scanner;

public class ex4 {

    // Méthode pour lire un entier strictement positif
    public static int lectureN() {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Donner un entier strictement positif : ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    
    public static boolean estArmstrong(int n) {
        int original = n;
        int somme = 0;
        while (n > 0) {
            int chiffre = n % 10;
            somme += chiffre * chiffre * chiffre; 
            n /= 10;
        }
        return somme == original;
    }

    public static void main(String[] args) {
        int limite = lectureN(); 
        System.out.println("Nombres d'Armstrong inférieurs à " + limite + " :");
        for (int i = 1; i < limite; i++) {
            if (estArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}
