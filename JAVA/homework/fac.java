package homework;
import java.util.*;
public class fac
{
  
    static int a;
    static int fact=1;
    static int i=1;

     static Scanner ob=new Scanner(System.in);

    static void input()
    {
      a=ob.nextInt();
    }

    static void fact()
    {
        for(int i=1;i<=a;i++)
        {
            fact=fact*i;
        }
    }

    static void disp()
    {
        System.out.println("factorial of a no. is ="+fact);
    }

    public static void main(String arg[])
    {
      System.out.println("enter the number=");
      input();
      fact();
      disp();

    }

}












    

