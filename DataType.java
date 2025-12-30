public class DataType
{
   public static void main(String[] args)
   {
      int x;
      x=3;
      System.out.println(x);
      x=120;
      System.out.println(120);
      //長整數，數字後面要加 L
      long y= 300000000000000L;
      System.out.println(y);
      //浮點數，預設為 double型態
      double m= 3.14159268;
      System.out.println(m);
      //單精度浮點數，數字後面要加 F
      float n= 3.14159268F;
      System.out.println(n);
      //布林值
      boolean b;
      b=true;
      System.out.println(b);
      //字元
      char c= 'a';
      System.out.println(c);
      //字串
      String s="你好";
      System.out.println(s);
   }
}