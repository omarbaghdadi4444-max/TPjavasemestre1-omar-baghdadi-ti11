import java.util.Scanner;
public class ex2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,aux;
        System.out.println("donner un nombre a ");
        a=sc.nextInt();
        System.out.println("donner un autre nombre b ");
        b=sc.nextInt();
        aux=a;
        a=b;
        b=aux;

        System.out.println("a="+a);
        System.out.println("b="+b);




    }





}
