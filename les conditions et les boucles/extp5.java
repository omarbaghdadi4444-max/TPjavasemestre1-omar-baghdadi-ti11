import java.util.Scanner;

public class extp5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mois, annee, jours = 1;

        do {
            System.out.print("Entrez un numéro de mois (1 à 12) : ");
            mois = sc.nextInt();
        } while (mois < 1 || mois > 12); 

        System.out.print("Entrez l'année : ");
        annee = sc.nextInt();

        switch (mois) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                jours = 31;
                break;
            case 4: case 6: case 9: case 11:
                jours = 30;
                break;
            case 2:
                if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0)) {
                    jours = 29;
                } else {
                    jours = 28;
                }
                break;
        }

        System.out.println("Le mois " + mois + " de l'année " + annee + " contient " + jours + " jours.");
    }
}
