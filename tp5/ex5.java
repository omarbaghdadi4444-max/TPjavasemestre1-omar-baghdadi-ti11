import java.util.Scanner;
public class ex5 {
    public static double puissance(double x,int n){
        double p=1;
        for(int i=1;i<=n;i++) p*=x;
        return p;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Donner x : ");
        double x=sc.nextDouble();
        System.out.print("Donner n : ");
        int n=sc.nextInt();
        System.out.println(x+"^"+n+" = "+puissance(x,n));
    }
}
