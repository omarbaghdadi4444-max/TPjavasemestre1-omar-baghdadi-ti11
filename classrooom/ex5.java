import java.util.Scanner;
public class ex5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int s;
        do { 
            System.out.println("Donner un entier");
            s=sc.nextInt();
        } while (s<0);
        if(s>60);
        int m=s/60;
        s=s%60;
        if(m>60);
        int h=m/60;
        m=m%60;
        System.out.println("le nombre est "+h+" heure "+m+"  minute "+s+" second");



            
        }

        



    }



