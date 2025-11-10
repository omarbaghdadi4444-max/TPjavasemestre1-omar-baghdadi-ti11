import java.util.Scanner;

public class ex2 {
    
    public static int lectureN() {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Donner un entier strictement positif : ");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    public static int Compter(int n) {
        int nb = 0;
        while (n > 0) {
            n = n / 10;
            nb++;
        }
        return nb;
    }

    public static void main(String[] args) {
        int nombre = lectureN();
        int nbChiffres = Compter(nombre);
        System.out.println("Le nombre de chiffres de " + nombre + " est : " + nbChiffres);
    }
} 