
class A
{
    void call(String msg)
    {
        System.out.print("["+msg);

        try
        {
            Thread.sleep(1000);
        }

        catch(Exception e)
        {}


         System.out.println("]");
    }


}

class B implements Runnable 
{
    Thread T;
    String msg;

    A A1;

    B(String s,A X1)            // A X1=new A();
    {
        msg=s;
        A1=X1;                  //this X1 is new A() ie object of the function---A1=new A();
        T=new Thread(this); 
        T.start();              //this will call run function

    }

    public void run()
    {
        synchronized(A1)
        {
            A1.call(msg);
        }
    }


}

 class output
{
    public static void main(String[] args)
    {
        A X1=new A();
        B B1=new B("hello", X1);    //In synchronise we need to make same object from class A 
        B B2=new B("world", X1);
        B B3=new B("bye",X1);

         try
        {
            B1.T.join();
            B2.T.join();
            B3.T.join();
            
            
        }
        catch (Exception e )
        {}
    
    }
}

