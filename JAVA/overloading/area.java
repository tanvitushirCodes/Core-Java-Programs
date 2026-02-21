package overloading;

//constructor overloading

import java.util.*;
class area 
{
   area(int x) 
   {
    System.out.println("The area of square is="+(x*x));
   }

   area(int x,int y)
   {
    System.out.println("The area of rectangle is="+(x*y));
   }

   area(float x)
   {
      System.out.println("The area of circle is="+(3.14 *x*x));
   }


   public static void main(String[] args)
   {
         area A1=new area(4);
         area A2=new area(3, 05);
         area A3=new area(5.2f); //float
   }
}


