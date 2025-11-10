import java.util.StringTokenizer;
public class  tonkenizerDemo{
    public static void main(String[] args) {
        String texte1 = "bonjour les Etudiants,bienvenue en java!";
        StringTokenizer str1= new StringTokenizer(texte1);
        System.out.println("Decopage du texte en mots: ");
        while(st1.hasMoreToken());{

             System.out.println(st1.nextToken());

        }
    System.out.println("le texte principale est: "+texte1);
    }
}