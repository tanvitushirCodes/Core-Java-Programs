package homework;
import java.util.*;
 class primestatic
{
   static int a;
   static int i=2;
   static boolean flag=true;
   static Scanner ob=new Scanner(System.in);

   static void input()
   {
    a=ob.nextInt();
   }

   static void check()
   {
    for(i=2;i<a;i++)
    {
        if(a%i==0)
        {
           flag=false;
           break; 
        }

        
        
    }
   }

   static void disp()
   {
      if(flag)
      {
        System.out.println("it is a prime number");
      }
      else 
      {
        System.out.println("it is not a prime number");
      }
   }

   public static void main(String[] args)
   {

    System.out.println("enter the number");
    input();
    check();
    disp();
    
   }

}

