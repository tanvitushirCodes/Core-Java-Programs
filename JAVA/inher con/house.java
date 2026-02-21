import java.util.*;

// FUNCTION OVERRIDING

class furniture
{
    int w,h;
    String colour;

    static Scanner ob =new Scanner(System.in);

   void input()
    {
        System.out.println("Enter the width and height ");
    w=ob.nextInt();
    h=ob.nextInt();

     System.out.println("Enter the  colour ");
    colour=ob.next();
    }
    void disp()
    {
        System.out.print(w+"\t"+h+"\t"+colour+"\t");
       
    }
}

  class chair extends furniture
  {
    int number;
    
     void input()
     {
        super.input();
        System.out.println("no. of legs");
    number=ob.nextInt();
     }

     void disp()
     {
         super.disp();
         System.out.print(number+"\t");
          System.out.println();
     }
  }

  class bookshelf extends furniture
  {
    int shelf;

    void input()
    {
        super.input();
         System.out.println("no. of shelfs");
       shelf=ob.nextInt();  
    }
    void disp()
    {
         super.disp();
         System.out.print(shelf+"\t");
        
    }

  }


class house 
{
    public static void main(String[] args) 
    {
        

    chair C1= new chair();
    bookshelf B1=new bookshelf();

    C1.input();
    C1.disp();
    B1.input();
    B1.disp();

    }

}
