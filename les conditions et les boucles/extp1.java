import java.util.Scanner;
public class extp1{
    public static void main(String[] arg){
    Scanner sc=new Scanner(System.in);
    double t;
    System.out.println("donner la valeur de la temperature de l eau: ");
    t=sc.nextDouble();
    if(t<=0){
    System.out.println("glace");}
    else if (0<t&& t<=100){
    System.out.println("eau");}
    else{
    System.out.println("Vapeur");}
}
}