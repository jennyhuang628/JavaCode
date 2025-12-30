import java.util.Scanner;

public class ConditionalStatement
{
   public static void main(String[] args)
   {

       Scanner s= new Scanner(System.in);
       System.out.println("請問你想要領多少錢");
       int money = s.nextInt();
       if(money>100000){
           System.out.println("太多了不能領");
       }else{
           System.out.println("OK錢在這裡'");
       }
   }
}