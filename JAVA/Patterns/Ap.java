package Patterns;
public
 class Ap 
{
    public static void main(String[] args) 
    {
        
    int sp=3;
    
  for(int i=65;i<=68;i++)
  {
    
    for(int j=1;j<=sp;j++)
    {
        System.out.print(" ");
    }

    
    for(int k=65;k<=i;k++)
    {
        System.out.print((char)k);
    }

    for(int k=i-1;k>=65;k--)
    {
        System.out.print((char)k);
    }
    
   System.out.println();
    sp--;

  }
}
}
