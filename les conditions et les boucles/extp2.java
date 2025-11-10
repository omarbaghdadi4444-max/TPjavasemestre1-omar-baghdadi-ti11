
import java.util.Scanner;

public class extp2{
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);
       int m;
       System.out.println("donner le numero de mois: ");
       m=sc.nextInt();
    do{
        System.out.println();
        m=sc.nextInt();
        
    }
    
       while((m>12)||(m<2));
       switch(m){
        case 1:
        case 2:
        case 12:
            System.out.print("le mois  n"+m+"est hiver ");
            break;
        case 3:
        case 4:
        case 5:
            System.out.println("le moisn"+m+"est printemps ");
            break;
         case 6:
        case 7:
        case 8:
            System.out.println("le moisn"+m+"est ete ");
            break;
         case 9:
        case 10:
        case 11:
            System.out.println("le moisn"+m+"est automne ");
            break;
        default:
            System.out.print("donner le numero do mois"); 
        
        
       }
        
       


    }
}