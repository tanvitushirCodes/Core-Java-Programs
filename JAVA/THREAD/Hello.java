package THREAD;
import java.util.*;

public class Hello extends Thread
{
    public void run()
    {

    String s = "Hello";

    for(int i=0;i<s.length();i++)
    {

       s=s.substring(1,5)+s.charAt(0);
            try
            {
                Thread.sleep(500);
            }

            catch (InterruptedException e)
            {

            }
            System.out.println(s);
    }
}

         public static void main(String[] args) 
         {
            Hello H1=new Hello();
            H1.start();
         }
}



