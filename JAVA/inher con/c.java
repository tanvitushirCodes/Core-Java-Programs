import java.util.*;



class a
{
    int a,b,c;
    static Scanner ob=new Scanner(System.in);

    void input()
    {
        System.out.println("Enter number a and b--");
        a=ob.nextInt();
        b=ob.nextInt();
    }

    void sum()
    {
        c=a+b;
    }

    void disp()
    {
        System.out.println("Result is-"+c);
    }

}

class B extends a
{
   

    void multiply()
    {
        c=a*b;
    }
}    

   
    class c
{
    public static void main(String[] args)
    {
        a A1=new a();
        B B1=new B();

        A1.input();
        A1.sum();

        B1.input();
        B1.multiply();


     
        A1.disp();
        B1.disp();


    }
}



