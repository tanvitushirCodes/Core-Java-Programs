package overloading;
public 

// FUNCTION OVERLOADING

class fun 
{
    
   void input(int x) 
   {
       System.out.println("the area of square is"+(x*x));
   }

    void input(int x,int y) 
    {
          System.out.println("the area of rectangle is"+(x*y));
    }

    void input(float x)
    {
          System.out.println("the area of circle is"+(3.14*x*x));
    }

    public static void main(String[] args)
    {
        fun F1=new fun(); //for function overloading we donot require diff objects
        F1.input(3);
        F1.input(4, 07);
        F1.input(3.4f);
    }

}

