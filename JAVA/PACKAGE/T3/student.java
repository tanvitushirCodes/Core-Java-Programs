package T3;



import java.util.*;

public class student
{
    public String name;
    public int roll;
    Scanner ob= new Scanner(System.in);

    public void getinfo()
    {
        System.out.println("Enter the name:");
        name=ob.nextLine();
        System.out.println("Enter the roll:");
        roll=ob.nextInt();
    }
}
