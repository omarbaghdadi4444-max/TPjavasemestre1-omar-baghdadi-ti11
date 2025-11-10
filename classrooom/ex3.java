import java.util.Scanner;
public class ex3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,c,u,d;
        do { 
            System.out.println("Donner un nombre de 3 chiffre");
            a=sc.nextInt();
        } while (a<100||a>999);
        c=a/100;
        d=(a/10)%10;
        u=(a%10);
        int s=c+d+u;
        System.out.println("votre nombre est: "+a+" et la somme ces chiffre est: "+s);
        


        

        
    }




}