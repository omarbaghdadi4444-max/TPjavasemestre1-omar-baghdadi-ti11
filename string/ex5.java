import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texte;
        int r = 0;
        do {
            System.out.print("Donner un texte (max 50 caractères) : ");
            texte = sc.nextLine();
        } while (texte.length() > 50);
        for (int i = 0; i < texte.length(); i++) {
            char c = texte.charAt(i);
            if (c >= 'a' && c <= 'z') {
                r++;
            }
        }

        System.out.println("Le nombre de lettres minuscules est : " + r);
    }
}
