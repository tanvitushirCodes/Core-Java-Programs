package homework;
import java.util.*;

public class factorial

{
  int a;
  int i;
  int fac=1;

  Scanner ob =new Scanner(System.in);

void input()
{
  a=ob.nextInt();
}

void fac()
{
  for(int i=1;i<=a;i++){
    fac=fac*i;
  }
}

void disp()
{
  System.out.println("factorial is ="+fac);
}

public static void main(String arg[])
{
  factorial f1=new factorial();
  System.out.println("enter the number:");
  f1.input();
  f1.fac();
  f1.disp();

  factorial f2=new factorial();
  System.out.println("enter the number:");
  f2.input();
  f2.fac();
  f2.disp();

}

}


