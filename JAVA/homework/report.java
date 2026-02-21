package homework;
import java.util.*;

class report
{
    int phy,chem,maths,total;
    int percentage;
    String name;
    Scanner ob=new Scanner(System.in);


void input()
{
    System.out.print(" enter name of the student=" );
    name=ob.next();

    System.out.print(" enter physics marks=");
    phy=ob.nextInt();


    System.out.print(" enter chemistry marks=");
    chem=ob.nextInt();

    System.out.print(" enter maths marks=");
    maths=ob.nextInt();
   
   


}

void marks()
{
    total=phy+chem+maths;
    percentage=(total*300)/100;
}

void disp()
{
    System.out.println(name+"\t"+ phy+"\t"+chem+"\t"+maths+"\t"+total+"\t"+percentage+"\t");
}

public static void main(String[] args) 
{
    report n1=new report();
    n1.input();
    n1.marks();

    report n2=new report();
    n2.input();
    n2.marks();

    System.out.println("___________________________________________________________________________________________");
    System.out.println("name\tphy\tchem\tmaths\ttotal\tpercentage\t");
    System.out.println("____________________________________________________________________________________________");
    n1.disp();
    n2.disp();

     System.out.println("____________________________________________________________________________________________");


}



    
}












   
    


