

import java.util.*;

import THREAD.A;

class A
{
     Scanner ob=new Scanner(System.in);
      int b;

     void det()
     {
        System.out.println("Enter the number-");
        b=ob.nextInt();
     } 
}


class B extends A
{
    void det()
    {
        int d;
        
        int count=0;
        int c=1;
        super.det();
        d=b;
        if(b%7==0 || b%10 == 7)
        {
            System.out.println("Its a buzz number");
        }
        else
        {
            System.out.println("Its not a buzz number");
        }
        while(b>0)
        {
            b=b/10;
            c=c*10;
        }
        System.out.println(d+".     "+c);
        if(d*d%c==d)
        {
            System.out.println("Its a automorphic number");
        }
        else 
        {
            System.out.println("Its not a automorphic number");
        }
    }
}

class buzz 
{
   public static void main(String[] args)
   {
        B b1=new B();
        b1.det();
   }
}
