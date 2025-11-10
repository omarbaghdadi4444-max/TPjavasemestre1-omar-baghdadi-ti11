import java.util.Scanner;
public class ex6 {
    public static long FACT(int n){
        long f=1;
        for(int i=2;i<=n;i++) f*=i;
        return f;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Donner N : ");
        int n=sc.nextInt();
        System.out.println(n+"! = "+FACT(n));
    }
}
