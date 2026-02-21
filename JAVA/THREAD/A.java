package THREAD;
class T extends Thread
{
    public void run()
    {
        for(int i=1;i<=10;i++)
            {
                
                try
                {
                    Thread.sleep(500);
                }
                catch(InterruptedException e)
                {

                }
                System.out.println(i);
            }
    }
}
class A 
{   public static void main(String arg[])
    {
        T T1 = new T();
        T1.start();
    }
}