package Patterns;

class fp 
{
    public static void main(String[] args)
    {
        int fac=1;
       

        for(int i=5;i>0;i--)
        {
            for(int j=i;j>=1;j--)
            {
                fac=fac*j;
            }
            System.out.println(i+"="+ fac);
            fac=1;
        }
    
      
    }
}
