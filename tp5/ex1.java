import java.util.Scanner;

public class ex1 {


    public static int lectureN(Scanner sc) {
        int n;
       
        do {
            System.out.print("Entrez un entier strictement positif : ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Erreur : le nombre doit être > 0 !");
            }
        } while (n <= 0);
        return n;
        }


    public static boolean estPair(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 1;
        while (i <= 10) {
            int n = lectureN(sc); 
            if (estPair(n)) {
                System.out.println(n + " est pair");
            } else {
                System.out.println(n + " est impair");
            }
            i++;
        }

        sc.close();
    }
}