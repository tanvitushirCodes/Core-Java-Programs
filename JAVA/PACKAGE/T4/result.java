package T4;

//classes are derived--function override(inheritance)

public class result extends T3.test
{
   
    int r;

   public void getinfo()
    {
        
        super.getinfo();

        r=p+c+m;

        System.out.println("The result is:");
        System.out.println(r);
    }
}
