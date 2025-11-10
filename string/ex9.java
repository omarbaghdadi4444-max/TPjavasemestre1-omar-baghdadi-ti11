import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ligne;
        String[] infos;

        do {
            System.out.println("Veuillez saisir vos coordonnées séparées par des virgules :");
            System.out.println("(Nom et prénom, Date de naissance, Ville, Spécialité, Année du bac)");
            ligne = sc.nextLine();

            infos = ligne.split(",");

            if (infos.length < 5) {
                System.out.println("Erreur : il faut 5 informations séparées par des virgules !");
            }

        } while (infos.length < 5);
        for (int i = 0; i < infos.length; i++) {
            infos[i] = infos[i].trim();
        }
        System.out.println("Votre nom et prénom est : " + infos[0]+infos[1]);
        System.out.println("Votre date de naissance est : " + infos[2]);
        System.out.println("Votre ville est : " + infos[3]);
        System.out.println("Votre spécialité est : " + infos[4]);
        System.out.println("Votre année du bac est : " + infos[5]);
    }
}
