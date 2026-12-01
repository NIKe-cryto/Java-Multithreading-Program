package blc;

public class Drawer extends Thread {

	 private Account account; 
	 //int size=Integer.parseInt(IO.readln());
	 public Drawer(Account account)
	 {
		 this.account=account;
	 }
	 @Override
	 public void run()
	 {
		 int withdrawal[] = {1000,3000,4000};
		 for(int withdrawals:withdrawal)
		 {
			 account.withdraw(withdrawals);
			 try {
				
				 Thread.sleep(1000);
			 }
			 catch(InterruptedException e)
			 {
				 
			 }
		 }
	 }
	
	 }



