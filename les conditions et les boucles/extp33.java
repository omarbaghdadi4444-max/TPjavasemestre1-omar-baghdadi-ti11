import java.util.Scanner;

public class extp33{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

    
        System.out.print("Entrez un nombre compris entre 1 et 10 : ");

        
        do  {
            System.out.println("Erreur: veuillez entrer un nombre entre 1 et 10 : ");
            n=sc.nextInt();
        } 
        while((n < 1 || n > 10));
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }

       
    }
