
 class a implements Runnable
{
    Thread T1;
    a()
    {
        T1=new Thread(this);
        T1.start();
    }
     public void run()
    {
        for (int i=1;i<11;i++)
        {
             try
            {
                Thread.sleep(50);
            }
            catch (InterruptedException e)
            { }
           
             System.out.println(i);
        }

         
    }

    public static void main(String[] args)
    {
         a a1=new a();
         a a2=new a();
         
    }
}
