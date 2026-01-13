package W10;



public class bankapp
{
    public static void main(String[]args)
    {
        saving aac1=new saving(10001,"yujit ",10000);
        current aac2=new current(10002,"ram ",1000);
        
        double interest1=aac1.calculatecompoundinterest(5);
        double interest2=aac2.calculatecompoundinterest(5);
        
        System.out.println("compound interest of saving :"+interest1);
        System.out.println("compound interest of current :"+interest2);
    }
}