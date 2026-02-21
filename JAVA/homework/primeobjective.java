package homework;
import java.util.*;

class prime

{
    int a;
    int i=2;
    boolean flag=true;
    Scanner ob=new Scanner(System.in);

    void input()
   {
       a=ob.nextInt();
   }

    void check()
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

    void disp()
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

    prime p1= new prime();
    p1.input();
    p1.check();
    p1.disp();

    prime p2= new prime();
    p2.input();
    p2.check();
    p2.disp();
    
   }
}

