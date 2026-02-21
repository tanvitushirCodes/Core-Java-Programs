
class h 
{
    public static void main(String[] args) 
    {
        // int a=10,b=0,c;
        // try
        // {
        //     c=a/b;
        //     System.out.println(c);
        // }
        // catch(ArithmeticException e)
        // {
        //     System.out.println("Division Error");
        // }

        // System.out.println("Good Going");
        // System.out.println("bye");
    
      int a[]={10,0};
      try
      {
          int b = a[0]/a[2];
           System.out.println(b);
        
      }
      catch(Exception e)
      {
        System.out.println(e.getMessage());
      }
      try
      {
          int c=a[0]/a[1];
          System.out.println(c);
      }
      catch(Exception e)
      {
        System.out.println(e.getMessage());
      }
   
       System.out.println("Good Going");
       
       
       System.out.println("bye");
    }
}

