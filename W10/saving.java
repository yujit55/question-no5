package W10;



public class saving extends bankaccount

{
 public saving (long accountnumber , String holdername , double balance)
 {
     super (accountnumber , holdername , balance);
 }
 @Override
 protected double getinterest()
 {
     return 2.0;
 }
 
}