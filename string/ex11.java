import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch;
        char m;
        int a = 0;
        do {
            System.out.println("Donne une chaîne de caractères (maximum 20 caractères) :");
            ch = sc.nextLine();
        } while (ch.length() > 20);

        System.out.println("Donne le caractère à chercher :");
        m = sc.next().charAt(0);
        for (int i = 0; i < ch.length(); i++) {
            if (ch.charAt(i) == m) {
                a++;
            }
        }

        System.out.println("Le nombre d'occurrences de '" + m + "' dans \"" + ch + "\" est : " + a);

        sc.close();
    }
}
