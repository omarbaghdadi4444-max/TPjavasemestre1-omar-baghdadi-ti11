import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Donner un entier : ");
        n = sc.nextInt();
        String ch = String.valueOf(n);
        System.out.println("L'entier converti en chaîne est : " + ch);
    }
}
