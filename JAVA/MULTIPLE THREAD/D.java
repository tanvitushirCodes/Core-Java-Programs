import java.util.*;

class A extends Thread
{
    public void run()
    {
        for (int i=1;i<11;i++)
        {
           
             System.out.println( "a"+i);
        }

         
    }

}

class B extends Thread
{
    public void run()
    {
        for (int i=1;i<11;i++)
        {
             try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            { }
           
             System.out.println("b"+i);
        }

         
    }

}

class C extends Thread
{
    public void run()
    {
        for (int i=1;i<11;i++)
        {
            if(i==5)
            {
                stop();
            }
             System.out.println("c"+i);
        }

         
    }

}


 class D
{
    public static void main(String[] args)
    {
      
        A a1=new A();
        a1.start();

        B b1=new B();
        b1.start();

        C c1=new C();
        c1.start();


    }
}
