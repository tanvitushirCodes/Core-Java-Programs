package Patterns;
public
 class NP 
{
     public static void main(String[] args) 
     {
        int b=2;

       for(int i=1;i<=4;i++)
       {
        for(int j=i;j<b;j++)
        {
            System.out.print(j);
        }

        b=b+2;

        System.out.println();

       }

     }
}
