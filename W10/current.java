package W10;



public class current extends bankaccount

{
   public current (long accountnumber , String holdername , double balance)
   {
       super (accountnumber , holdername, balance );
   }
   @Override
   protected double getinterest ()
   {
       return 2.0;
   }

}