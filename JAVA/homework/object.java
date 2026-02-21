package homework;
import java.util.*;
class object
{
  //search the code 
    int code,basic;
    String name;
    Scanner ob= new Scanner(System.in);

    void input()
    {
       System.out.print("The code of the employee is:");
       code=ob.nextInt();
       System.out.print("Name of the employee is:");
       name=ob.next();
       System.out.print("The basic salary of the employee is:");
       basic=ob.nextInt();
    }

    void disp()
    {
        
        System.out.println(code+"\t"+name+"\t"+basic+"\t");
        
    }

   
    public static void main(String[] args)
    {

        object E[]= new object[3];
        Scanner ob=new Scanner(System.in);

        for(int i=0;i<3;i++)
        {
            E[i] = new object(); //this is to initialise each object
            E[i].input();
        }

        System.out.println("The Display Info is::");
        System.out.println("_______________________________");
        System.out.println("code\tname\tbasic\t");
        System.out.println("_______________________________");
        for(int i=0;i<3;i++)
        {
            E[i].disp();
        }

          System.out.println("The Code to be found is is::");

          int cf;//code to be found 
          cf=ob.nextInt();
           for(int i=0;i<3;i++)
          {
            if(E[i].code==cf)
      {
        System.out.println("found");
        E[i].disp();
      }
      if(i>2)
      {
        System.out.println(" not found ");
      }
        
    }
        
    }

}


