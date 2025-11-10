import java.util.Scanner;
public class ex4 {
    public static void main(String[]arg){
        Scanner sc =new Scanner(System.in);
        int n,c,d,u,aux;
        do { 
            System.out.println("Donner un entier de 3 chiffres ");
            n=sc.nextInt();
        } while (n<100||n>999);
        c=(n/100);
        d=(n/10)%10;
        u=(n%10);
        System.out.println("les cas possible sont:");
        System.out.println(n);
        System.out.println(""+d+""+""+c+""+u);
        System.out.println(""+d+""+u+""+""+c);
        System.out.println(""+u+""+d+""+c);
        System.out.println(""+u+""+c+""+d);
        System.out.println(""+c+""+d+""+u);
        System.out.println(""+c+""+u+""+d);







    }





}