package homework;
import java.util.*;
class numbers
{
  //print numbers till 10 in an array and 0 after that
   public static void main(String[] args)
    {
      int a[][]=new int[4][3];
      Scanner ob=new Scanner(System.in);
      int i,j;
      int c=0;

      for(i=0;i<4;i++)
      {
        for(j=0;j<3;j++)
        {
            a[i][j]=++c;
            if(c<11)
            {
               System.out.print(a[i][j]+"\t");
            }
            else

            {
              System.out.print("0"+"\t");
            }


        }
        System.out.println();
      }

    }
    

}


