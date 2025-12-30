public class Loop
{
   public static void main(String[] args)
   {
    //while (true){
    //    System.out.println("loop");
    //}
    //    int x=2;
    //    while (x<=6){
    //    System.out.println(x);
    //    x=x+2;
    //       }
    //    for(int x=2; x<=6;x=x+2){
    //         System.out.println(x);
    //    }
       //計算 1+2+3+...+100總和
       int total=0;
       for(int n=1;n<=100;n++){
           total=total+n;
       }
       System.out.println(total);
   }
}