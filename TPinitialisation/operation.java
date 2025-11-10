public class operation{
 public static void main(String[] args){
   int A=8, int B=17;
   boolean Res ;
   Res= A>B;
 
   System.out.println("!(A>B):"+Res);
   Res= A==B;
   Systeme.out.println("A==B":+Res);
   Res=A!=B;
   Systeme.out.println("A==B"+Res);
   Systeme.out.println("A!=B:"+Res);
   Res=(A<B)&(A==B);
   System.out.println ("(A>B)&(A==B)?:");
   Res = (A<B)|(A==B);
   Systeme.out.println("(A<B)|(A==B)?"+Res);
   Res=(A<B)^(A==B);
   Systeme.out.println("(A<B)^(A==B)?"+Res);
   Res=A<B? true:false;
   Systeme.out.println("A<B?true:false?"+Res);
 }
}
