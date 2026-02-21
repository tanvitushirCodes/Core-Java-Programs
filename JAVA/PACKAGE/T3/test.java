package T3;

public class test extends student
{
    public int p,c,m;

    public void getinfo()
    {
        
        super.getinfo();

        System.out.println("Enter the marks of physics:");
        p=ob.nextInt();
        System.out.println("Enter the marks of chem:");
        c=ob.nextInt();
        System.out.println("Enter the marks of maths:");
        m=ob.nextInt();

    }
}
