import java.util.*;

class a
{
    int numa;
    static Scanner ob=new Scanner(System.in);

    void cal()
    {
         System.out.println("Enter the number a--");
         numa=ob.nextInt();

    }

}

class b extends a
{
    void cal()
    {
       
        super.cal();
       
        int numb;
       int p=1;
        System.out.println("Enter the number b--");
         numb=ob.nextInt();


        

        for(int i=1;i<=numb;i++)
        {
            p=numa*p;
        }

          System.out.println(numa + "^" + numb + " = " + p);

    }
}

class c extends a
{
    void cal()
    {
      
      
       super.cal();
      
      int numc;
       int hcf=1;
       
        System.out.println("Enter the number c--");
         numc=ob.nextInt();


      

        for(int i=1;i<=numa&&i<=numc;i++)
        {
            if(numa%i==0 && numc%i==0)
            {
                hcf=i;
            }
        }

       System.out.println("HCF of " + numa + " and " + numc + " = " + hcf);

    }
}


class NUM 
{
   public static void main(String[] args) 
   {
     b B1=new b();
     c C1= new c();

    B1.cal();
    C1.cal();
   }
   
}