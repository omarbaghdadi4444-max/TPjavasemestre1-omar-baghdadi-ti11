import java.util.Scanner;

public class ex41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch;

        
        do {
            System.out.print("Donner une chaîne (max 30 caractères) : ");
            ch = sc.nextLine();
        } while (ch.length() > 30);

        StringBuilder code = new StringBuilder();

        // Codage de la chaîne
        for (int i = 0; i < ch.length(); i++) {
            char c = ch.charAt(i);

            if (c >= 'a' && c <= 'z') {
                c=(char) ('a' + (c -'a'+ 3) % 26);
            } 
            else if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + 3) % 26);
            }

            code.append(c);
        }
            System.out.println("Chaîne codée : " + code);
    }}