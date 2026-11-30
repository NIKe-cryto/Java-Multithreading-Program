package blc;

public class Depositer extends Thread{
	
	 private Account account;
	 
	 public Depositer(Account account)
	 {
		 this.account=account;
	 }
	 
	 @Override
	 public void run()
	 {
		 int deposite[]= {1000,2000,3000};
	 

	 for(int deposites :deposite)
	 {
		 account.deposite(deposites);
		 try {
			
			 Thread.sleep(1000);
		 }
		 catch(InterruptedException e)
		 {
			e.printStackTrace();
		 }
	 }
	 }
}
