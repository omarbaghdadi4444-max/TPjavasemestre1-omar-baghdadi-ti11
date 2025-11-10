import java.util.Scanner;
public class saisibuffer{
    public static void main (String[]arg){

        Scanner sc = new Scanner(System.in);
        System.out.println("Veuille saisir une phrase: ");
        String ch2= sc.nextLine();
        StringBuffer ch=new StringBuffer(ch2);
        System.out.println("le contenu du StringBuffer est :"+ ch);
        sc.close();

    }
}