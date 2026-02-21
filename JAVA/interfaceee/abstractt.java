package interfaceee;

import java.util.*;

// FATHER TO CHILD

interface shape 
{
    Scanner ob = new Scanner(System.in);
       void area();
     
}

class square implements shape
{
    public void area()
    {
      int x;
         System.out.println("The dimensions of the square");
          x = ob.nextInt();
          System.out.println("area of square is"+(x*x));
      }
       
    }

class rectangle implements shape
{
    public void area()
    {
       
        int x,y;
        System.out.print("enter the dimensions  of rectangle");
         x = ob.nextInt();
        y=ob.nextInt();
       System.out.println("area of rectangle is"+(x*y));
    }
}

class abstractt
{
    public static void main(String[] args)
    {
    
      shape S1=new square();
      S1.area();  

      S1=new rectangle();
      S1.area();

    }
    
}
