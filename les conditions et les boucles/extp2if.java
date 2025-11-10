

import java.util.Scanner;

public class Exercice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mois;

        System.out.print("Entrez le numéro du mois (1 à 12) : ");
        mois = sc.nextInt();

        if (mois == 12 || mois == 1 || mois == 2){
            System.out.println("Le mois n° " + mois + " correspond à la saison : Hiver");
        } else if (mois == 3 || mois == 4 || mois == 5) {
            System.out.println("Le mois n° " + mois + " correspond à la saison : Printemps");
        } else if (mois == 6 || mois == 7 || mois == 8) {
            System.out.println("Le mois n° " + mois + " correspond à la saison : Été");
        } else if (mois == 9 || mois == 10 || mois == 11) {
            System.out.println("Le mois n° " + mois + " correspond à la saison : Automne");
        } else {
            System.out.println("Numéro de mois invalide !");
        }
    }
}


