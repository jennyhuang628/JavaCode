public class DataTypeConversion
{
   public static void main(String[] args)
   {
    // 數字型態範圍大小排序double>float>long>int>short>byte
    // 小範圍轉大範圍
     byte x=3;
     int y=x;
     System.out.println(y);
     long z=y;
     System.out.println(z);
     double d=z;
     System.out.println(d);
    // 大範圍轉小範圍
     int x2=1024;
     byte y2 =(byte)x2;
     System.out.println(y2);
     long z2 =102400;
     int m =(int) z2;
     System.out.println(m);
    // 字串轉數字
     String text="34";
     int x3=Integer.parseInt(text);
     System.out.println(x3);
     text="3.1415";
     double dtext=Double.parseDouble(text);
     System.out.println(dtext);
    // 數字轉字串
    int x4=34;
    String s=String.valueOf(x4);
    System.out.println(s);
    long y3 =99999999;
    s=String.valueOf(y3);
    System.out.println(s);
   }
}