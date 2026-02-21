import java.util.*;
class rep 
{
    static Scanner ob=new Scanner(System.in);
    String Name;
    int Basic;
    int hra,da,conv,total;
    void input()
    {
        
        System.out.print("Enter the name--");
        Name=ob.next();
         
        System.out.print("Enter the Basic--");
        Basic=ob.nextInt();
    }

    void calculate()
    {
        

        hra=(20*Basic)/100;
        da=(15*Basic)/100;
        conv=(10*Basic)/100;

        total=hra+da+conv;

    }

    void disp()
    {
        System.out.println(Name+"\t"+Basic+"\t"+hra+"\t"+da+"\t"+conv+"\t"+total+"\t");

    }
    
    public static void main(String arg[])
    {
        System.out.println("Enter no. of employees");
        int n;
        n=ob.nextInt();

        rep a[];

        a=new rep[n];

        for(int i=0;i<n;i++)
        {
            a[i]=new rep();

        a[i].input();
        a[i].calculate();
    
        }


         System.out.println("Name\tBasic\thra\tda\tconv\ttotal\t");
         System.out.println("----------------------------------------------------");
        for(int i=0;i<n;i++)
        {
            a[i].disp();
        }
         
            
         
         System.out.println("----------------------------------------------------");
         String name1;
         System.out.print("Enter the name to be searched");
         name1 = ob.next();
        boolean flag=false;
         for(int i=0;i<n;i++)
         {
            if(a[i].Name.equals(name1))
            {
                flag=true;
                a[i].disp();
                break;
            }
         }
         if(!flag)
         {
            System.out.println("not found");
         }


        }
    
    
        

          
         
    
    }

    