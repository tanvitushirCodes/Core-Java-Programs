import java.util.*;

import P1.A;

//PARAMETRISE

class A
{

     static Scanner ob=new Scanner(System.in);
     int a;

    A(int x)
    {
        a=x;
    }
}


class B extends A
{
      int b;

      B(int x, int y)
      {
            super(x);
            b=y;
      }

        int c;
      void sum()
      {
        c=a+b;
      }

      void disp()
      {
        System.out.println("The sum of a and b is="+c);
      }


}


class par
{
    
    public static void main(String[] args)
    {
        B B1=new B(30,40);

        B1.sum();
        B1.disp();
    }
   
}
