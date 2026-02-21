package Patterns;

 class starpattern 
{
    public static void main(String[] args)
  {
     int a=2;
      int sp=2;
    for(int i=1;i<=3;i++)
    {
      for(int k=1;k<=sp;k++)
    {
       System.out.print(" ");

    } 
       
    for(int j=1;j<a;j++)
      {
        System.out.print("*");
      } 
      a=a+2;
      sp--;  

     System.out.println();

    }

    }
}
