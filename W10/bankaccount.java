package W10;


public class bankaccount
{
    private long accountnumber;
    private String holdername;
    private double balance;
    public bankaccount(long accountnumber , String holdername, double balance)
    {
    this.accountnumber=accountnumber;
    this.holdername=holdername;
    this.balance=balance;
    }
    public void setaccountnumber (long newaccountnumber)
    {
        this.accountnumber=newaccountnumber;
    }
    public long getaccountnumber()//accessors
    {
    return this.accountnumber;
    }
    public double getbalance()
    {
        return this.balance;
    }
    
    protected double getinterest()
    {
        return 0.0;
    }
    public double calculatecompoundinterest(double years)
    {
        return ((this.getbalance()*this.getinterest()*years)/100);
    }
}

