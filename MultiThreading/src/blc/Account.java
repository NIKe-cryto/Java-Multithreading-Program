package blc;

public class Account {
 private int balance = 500;
	 
	 public synchronized void  withdraw(int amount)
	 {
		 while(this.balance<amount)
		 {
			 try {
				 IO.println("Current balance: "+this.balance);
				 IO.println("Withdrawa Amount: "+amount);
				 System.err.println("Insufficint balance");
				 wait();
			 }
			 catch(InterruptedException e)
			 {
                e.printStackTrace();
             
			 }
		 }
		 
		 this.balance-=amount;
		 
		 IO.println(amount+" is Withdrawal Succesfully,Current Remainin Balance= "+this.balance);
		
		 notifyAll();
		
	 }
	 public synchronized void deposite(int amount)
	 {
		this.balance+=amount;
		IO.println("deposit amount: "+amount);
		IO.println(" Updated Balance: "+this.balance);
		notifyAll();

}
}
